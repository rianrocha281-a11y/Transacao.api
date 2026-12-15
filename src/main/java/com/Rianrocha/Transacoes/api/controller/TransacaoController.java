package com.Rianrocha.Transacoes.api.controller;

import com.Rianrocha.Transacoes.api.dto.TransacaoRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/transacoes")
@RestController
public class TransacaoController {
    @PostMapping
    public void salvarTransacao(@RequestBody TransacaoRequest transacaoRequest) {
    System.out.println(transacaoRequest);


    }
}
