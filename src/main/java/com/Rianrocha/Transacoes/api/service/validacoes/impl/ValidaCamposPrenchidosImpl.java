package com.Rianrocha.Transacoes.api.service.validacoes.impl;

import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import com.Rianrocha.Transacoes.api.expetion.FormularioException;
import com.Rianrocha.Transacoes.api.service.validacoes.Validacao;
import org.springframework.stereotype.Component;

@Component
public class ValidaCamposPrenchidosImpl implements Validacao {
    @Override
    public void validar(TransacaoRequest request) {
        if (request.valor() == 0 || request.datahora() == null) {
            throw new IllegalArgumentException("Campos obrigatórios não preenchidos.");
        }
        if (request.valor() == null || request.datahora() == null) {
       throw new FormularioException("Campos obrigatórios não preenchidos.");
        }
    }
}
