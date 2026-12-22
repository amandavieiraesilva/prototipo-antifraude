package com.amanda.prototipo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/analise")
public class AntifraudeController {

    @PostMapping
    public Map<String, Object> analisarTransacao(@RequestBody TransacaoRequest transacao) {
        // Regra simples de triagem de risco (madrugada ou valor alto)
        boolean horarioSuspeito = transacao.horaTransacao() >= 0 && transacao.horaTransacao() <= 5;
        boolean valorAlto = transacao.valor() > 5000.0;
        boolean cidadeAtipica =! transacao.cidadeOrigem().equalsIgnoreCase("Brasília");

        String nivelRisco = (horarioSuspeito || valorAlto || cidadeAtipica) ? "ALTO" : "BAIXO";

        String motivoAlerta;
        if (horarioSuspeito || valorAlto || cidadeAtipica) {
            motivoAlerta = "Alerta disparado: verifique horário, valor ou cidade.";
        } else {
            motivoAlerta = "Transação dentro do padrão.";
        }

        return Map.of(
                "statusAnalise", "CONCLUIDA",
                "titularMascarado", mascararCpf(transacao.cpf()),
                "valorAnalisado", transacao.valor(),
                "cidade", transacao.cidadeOrigem(),
                "nivelRisco", nivelRisco,
                "motivoAlerta", motivoAlerta

        );
    }

    // Proteção de dados (LGPD): evita expor o CPF completo na resposta ou em logs
    private String mascararCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return "CPF_INVALIDO";
        }
        return "***." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-**";
    }
}