package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.writer;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository.PedidoRepository;
import org.springframework.batch.integration.async.AsyncItemWriter;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ItemWriterConfig {

    @Bean
    public AsyncItemWriter<Pedido> asyncItemWriter(PedidoRepository pedidoRepository) {
        AsyncItemWriter<Pedido> asyncItemWriter = new AsyncItemWriter<>();
        asyncItemWriter.setDelegate(itemWriter(pedidoRepository));
        return asyncItemWriter;
    }
    
    public ItemWriter<Pedido> itemWriter(PedidoRepository pedidoRepository) {
        return items -> pedidoRepository.saveAnalysedOrder(items.getItems());
    }
}