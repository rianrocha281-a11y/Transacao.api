package com.Rianrocha.Transacoes.api.service;

import com.Rianrocha.Transacoes.api.domain.Transacao;
import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import com.Rianrocha.Transacoes.api.service.validacoes.Validacao;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TransacaoService {
    private final List<Transacao> transacoes = new java.util.ArrayList<>();

    private final List<Validacao> validacoes;

    public TransacaoService(List<Validacao> validacoes) {
        this.validacoes = validacoes;
    }

    public void salvar(TransacaoRequest request) {
        for (Validacao validacao : validacoes) {
            validacao.validar(request);
        }
        transacoes.add(new Transacao(request.valor(), request.datahora()));
    }
    public List<Transacao> listar() {
        return transacoes;
    }

}
