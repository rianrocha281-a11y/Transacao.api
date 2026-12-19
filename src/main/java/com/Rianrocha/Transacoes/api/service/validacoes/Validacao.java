package com.Rianrocha.Transacoes.api.service.validacoes;

import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;

public interface Validacao {

    void  validar(TransacaoRequest request);
}
