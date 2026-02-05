package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    private int idPedido;
    private int idCliente;
    private double valorTotal;
    private double pontuacaoRisco;
    private boolean aprovado;
}