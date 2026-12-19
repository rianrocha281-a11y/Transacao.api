package com.Rianrocha.Transacoes.api.controller;
import java.util.List;

import com.Rianrocha.Transacoes.api.domain.Transacao;
import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import com.Rianrocha.Transacoes.api.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RequestMapping("/transacoes")
@RestController
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public void salvar(@RequestBody TransacaoRequest request) {
        service.salvar(request);
    }

    @GetMapping
    public List<Transacao> listar() {
        return service.listar();
    }
}
