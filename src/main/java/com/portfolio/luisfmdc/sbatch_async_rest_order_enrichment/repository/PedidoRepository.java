package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;

import java.util.List;

public interface PedidoRepository {

    List<Pedido> findNewOrdersByChunkSize(int limit);
    void saveAnalysedOrder(List<? extends Pedido> pedidos);
}