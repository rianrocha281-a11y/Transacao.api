package com.Rianrocha.Transacoes.api.service.validacoes.impl;

import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import com.Rianrocha.Transacoes.api.expetion.DataHoraException;
import com.Rianrocha.Transacoes.api.expetion.FormularioException;
import com.Rianrocha.Transacoes.api.service.validacoes.Validacao;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
@Component
public class ValidarDataHora implements Validacao {

    @Override
    public void validar(TransacaoRequest request) {
        boolean isFuture = request.datahora().isAfter(OffsetDateTime.now());
        if (isFuture) {
            throw new DataHoraException("Data e hora da transação não podem ser futuras.");

        }

    }
}