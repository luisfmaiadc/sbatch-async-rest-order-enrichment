package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository.impl;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.mapper.PedidoMapper;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository.PedidoRepository;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlBatch;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@UseClasspathSqlLocator
public interface PedidoRepositoryImpl extends PedidoRepository {

    @Override
    @SqlQuery
    @RegisterRowMapper(PedidoMapper.class)
    List<Pedido> findNewOrdersByChunkSize(@Bind("limit") int limit);

    @Override
    @SqlBatch
    void saveAnalysedOrder(@BindBean List<? extends Pedido> pedidos);
}