package com.amanda.prototipo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class StatusController {

    @GetMapping("/status")
    public Map<String, Object> verificarStatus() {
        return Map.of(
                "servico", "API Protótipo de Análise de Risco e Antifraude",
                "status", "OPERACIONAL",
                "timestamp", LocalDateTime.now().toString()
        );
    }
}
