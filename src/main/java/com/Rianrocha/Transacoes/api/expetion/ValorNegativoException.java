package com.Rianrocha.Transacoes.api.expetion;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ValorNegativoException extends RuntimeException {
    public ValorNegativoException(String message) {
        super(message);
    }

}
