package com.Rianrocha.Transacoes.api.service;

import com.Rianrocha.Transacoes.api.domain.Transacao;
import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TransacaoService {
    private final List<Transacao> transacoes = new java.util.ArrayList<>();
    public void salvar(TransacaoRequest request) {
        transacoes.add(new Transacao(request.valor(), request.datahora()));
    }
    public List<Transacao> listar() {
        return transacoes;
    }

}
