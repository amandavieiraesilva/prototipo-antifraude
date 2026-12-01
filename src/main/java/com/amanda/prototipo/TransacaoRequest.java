package com.amanda.prototipo;

public record TransacaoRequest(
        String cpf,
        double valor,
        String cidadeOrigem,
        int horaTransacao
) {}