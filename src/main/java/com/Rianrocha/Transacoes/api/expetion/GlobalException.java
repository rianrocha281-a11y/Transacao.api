package com.Rianrocha.Transacoes.api.expetion;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    public record ErroResposta(
            int status,
            String erro,
            String mensagem,
            Instant timestamp
    ) {}

    @ExceptionHandler({
            FormularioException.class,
            DataHoraException.class,
            ValorNegativoException.class
    })
    public ResponseEntity<ErroResposta> tratarErro422(RuntimeException e) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

        ErroResposta corpo = new ErroResposta(
                status.value(),
                status.getReasonPhrase(),
                e.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(corpo);
    }
}