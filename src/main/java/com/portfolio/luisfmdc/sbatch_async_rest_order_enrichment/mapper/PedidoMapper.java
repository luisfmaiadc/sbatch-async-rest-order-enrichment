package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.mapper;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import org.jdbi.v3.core.mapper.RowMapper;
import org.jdbi.v3.core.statement.StatementContext;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PedidoMapper implements RowMapper<Pedido> {

    @Override
    public Pedido map(ResultSet rs, StatementContext ctx) throws SQLException {
        return Pedido.builder()
                .idPedido(rs.getInt("orderId"))
                .idCliente(rs.getInt("customerId"))
                .valorTotal(rs.getInt("totalValue"))
                .build();
    }
}