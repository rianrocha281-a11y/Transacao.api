package com.Rianrocha.Transacoes.api.service.validacoes.impl;

import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import com.Rianrocha.Transacoes.api.expetion.ValorNegativoException;
import com.Rianrocha.Transacoes.api.service.validacoes.Validacao;
import org.springframework.stereotype.Component;

@Component
public class ValidarValornegativoImpl implements Validacao {
    @Override
    public void validar(TransacaoRequest request) {
        if (request.valor() < 0) {
            throw new ValorNegativoException("Valor não pode ser negativo.");
        }
    }

}
