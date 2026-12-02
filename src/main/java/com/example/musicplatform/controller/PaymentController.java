package com.example.musicplatform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PaymentController {

    @GetMapping("/success")
    public ResponseEntity<Map<String, String>> paymentSuccess() {
        return ResponseEntity.ok(Map.of("message", "Pagamento completato con successo! Il tuo biglietto è confermato."));
    }

    @GetMapping("/cancel")
    public ResponseEntity<Map<String, String>> paymentCancelled() {
        return ResponseEntity.ok(Map.of("message", "Pagamento annullato. Nessun addebito effettuato."));
    }
}