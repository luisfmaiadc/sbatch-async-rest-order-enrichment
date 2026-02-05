package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.reader;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderEnrichmentReader implements ItemReader<Pedido> {

    @Value("${app.batch.chunk-size}")
    private int chunkSize;

    private final PedidoRepository pedidoRepository;
    private Iterator<Pedido> loteAtual = Collections.emptyIterator();

    @Override
    public Pedido read() {
        if (!loteAtual.hasNext()) {
            List<Pedido> page = fetchNextPage();
            if (page.isEmpty()) return null;

            loteAtual = page.iterator();
        }

        return loteAtual.next();
    }

    private List<Pedido> fetchNextPage() {
        return pedidoRepository.findNewOrdersByChunkSize(chunkSize);
    }
}