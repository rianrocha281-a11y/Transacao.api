package com.Rianrocha.Transacoes.api.dto;

import java.time.OffsetDateTime;

public record TransacaoRequest(Double valor, OffsetDateTime datahora) {
}
