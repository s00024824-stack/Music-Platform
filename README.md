# Music Platform API

Piattaforma REST per la gestione di una community musicale: artisti, album, tracce, eventi live, prenotazioni (con pagamento), playlist e generi. 
Progetto sviluppato per l'esame di **Programmazione Backend** ).

## Funzionalità principali
- Gestione utenti con ruoli (ADMIN, ARTIST, FAN) e autenticazione JWT
- Autorizzazione basata su ruolo e su ownership delle risorse
- Gestione completa (CRUD) di artisti, album, tracce, generi, eventi, prenotazioni, playlist
- Aggiornamento immagine profilo dopo la registrazione
- Ordinamento e aggregazioni sugli eventi (per data, statistiche per artista)
- Ricerca artisti/tracce reali tramite iTunes Search API
- Acquisto biglietti evento con pagamento simulato Stripe (test mode)

## Stack tecnologico

- **Java 21** + **Spring Boot 3**
- **Spring Data JPA** / Hibernate
- **PostgreSQL** (containerizzato con Docker)
- **Spring Security** + **JWT** (autenticazione stateless)
- **Lombok**
- **Bean Validation** (Jakarta Validation)
- **RestClient** (Spring) per l'integrazione con API esterne
- **Stripe Java SDK** (pagamenti, test mode)
- **Postman** per i test delle API (collection inclusa nel repository)

## Perché iTunes Search API e non Spotify

Il progetto usa come prima API esterna la **iTunes Search API** (gratuita, pubblica, senza autenticazione) invece di Spotify. Scelta dovuta a una modifica della piattaforma Spotify (inizio 2026), che da quel momento richiede un account Developer Premium per accedere alla Web API in modalità non estesa — requisito non compatibile con un progetto didattico. La seconda API esterna richiesta dal progetto è **Stripe** (test mode), usata per simulare il pagamento di un biglietto evento.

## Architettura

Struttura a livelli classica:

```
controller/   → espone gli endpoint REST
service/      → logica di business, regole di autorizzazione (ownership)
repository/   → accesso ai dati (Spring Data JPA)
model/        → entità JPA (+ enums in model.enums)
dto/          → oggetti di trasferimento dati (richieste/risposte, proiezioni)
security/     → JWT (JwtUtil, JwtAuthenticationFilter, SecurityUtils)
exception/    → eccezioni custom + GlobalExceptionHandler
config/       → SecurityConfig, StripeConfig
```

## Modello dei dati

8 entità principali (9 tabelle fisiche, dato che `User`/`Artist` condividono tabella tramite inheritance):

- **User** (classe base: email, password, nome, cognome, ruolo, immagine profilo)
- **Artist** (estende `User`, `SINGLE_TABLE` inheritance) — ha album, eventi, generi musicali
- **Album** — appartiene a un Artist, contiene Track
- **Track** — appartiene a un Album
- **Genre** — relazione many-to-many con Artist
- **Event** — concerto/evento, legato a un Artist, genera Booking
- **Booking** — prenotazione/acquisto biglietto di un utente per un evento (stati: `PENDING`, `CONFIRMED`, `CANCELLED`)
- **Playlist** — appartiene a uno User
- **PlaylistTrack** — entità ponte esplicita Playlist↔Track (con `position` e `addedAt`)

### Ruoli utente

`ADMIN`, `ARTIST`, `FAN` — assegnati alla registrazione, codificati nel token JWT.

## Autenticazione e autorizzazione

- **JWT stateless**: login (`POST /auth/login`) e registrazione (`POST /auth/register`) restituiscono un token da passare come header `Authorization: Bearer <token>` su tutte le richieste protette.
- **Autorizzazione su due livelli**:
    - **Role-based** (a livello di `SecurityConfig`): alcuni endpoint richiedono un ruolo specifico (es. `POST /events` → `ARTIST` o `ADMIN`; `DELETE /genres/{id}` → solo `ADMIN`).
    - **Ownership-based** (a livello di Service, via `SecurityUtils`): un utente può modificare/cancellare solo le risorse di cui è proprietario (es. un Artist può cancellare solo i propri Event/Album/Track; un utente può cancellare solo le proprie Booking/Playlist). Il ruolo `ADMIN` bypassa sempre il controllo di ownership.
- Password salvate con hashing **BCrypt**, mai restituite nelle risposte JSON (`@JsonProperty(access = WRITE_ONLY)`).

## API esterne integrate

1. **iTunes Search API** — `GET /music/search/{name}` — ricerca artisti/tracce reali
2. **Stripe** (test mode) — `GET /bookings/{id}/checkout` — genera una sessione di pagamento Stripe Checkout per il biglietto di un evento (testato con carta `4242 4242 4242 4242`)

## Panoramica degli endpoint principali

| Metodo | Endpoint | Note |
|---|---|---|
| POST | `/auth/register` | Pubblico |
| POST | `/auth/login` | Pubblico |
| GET | `/events` , `/events/{id}` | Pubblico |
| GET | `/events/sorted?direction=asc\|desc` | Ordinamento per data |
| GET | `/events/stats/artist/{artistId}` | Aggregazione (COUNT, AVG prezzo) |
| POST | `/events` | Richiede ruolo `ARTIST` o `ADMIN` |
| PUT / DELETE | `/events/{id}` | Richiede autenticazione + ownership |
| CRUD | `/artists`, `/albums`, `/tracks`, `/genres`, `/bookings`, `/playlists`, `/playlist-tracks` | Autenticato; DELETE con controllo ownership (eccetto `/genres`, solo `ADMIN`) |
| PATCH | `/users/me/profile-image` | Aggiorna l'immagine profilo dell'utente autenticato |
| GET | `/bookings/{id}/checkout` | Avvia pagamento Stripe |
| GET | `/music/search/{name}` | Ricerca su iTunes |

La collection Postman inclusa nel repository copre tutti gli endpoint sopra, con autenticazione automatica a livello di collection (cattura del token via script post-response sul login).

## Setup locale

### Prerequisiti
- JDK 21+
- Docker (per PostgreSQL)
- Maven

### Avvio del database
```bash
docker run --name musicplatform-db -e POSTGRES_DB=musicplatform \
  -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 -d postgres
```

### Variabili d'ambiente richieste
STRIPE_SECRET_KEY=sk_test_...
(mai committata nel codice o in `application.properties`; impostata come variabile d'ambiente)

### Avvio applicazione
```bash
mvn spring-boot:run
```
L'app parte sulla porta `8080`. Le tabelle vengono create automaticamente (`ddl-auto=update`).

### Test delle API
Importare in Postman la collection presente nel repository. 
Eseguire prima `POST /auth/login` (o `/register`): 
il token viene salvato automaticamente nella variabile di collection `{{token}}` 
e riutilizzato da tutte le altre richieste.

## Note per la valutazione

- Tutte le funzionalità sono rappresentate nella collection Postman allegata.
- Due endpoint legacy pre-esistenti all'introduzione di JWT (`POST /artists` diretto) 
non passano per `AuthService`, quindi non applicano hashing della password né assegnano un ruolo di default — comportamento noto e documentato, non un bug non rilevato.