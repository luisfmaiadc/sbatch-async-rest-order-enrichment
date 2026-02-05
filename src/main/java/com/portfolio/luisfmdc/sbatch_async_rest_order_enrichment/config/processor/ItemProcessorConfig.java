package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.processor;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.RiscoResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.integration.async.AsyncItemProcessor;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Configuration
public class ItemProcessorConfig {

    private static final RestTemplate restTemplate = new RestTemplate();

    @Bean
    public AsyncItemProcessor<Pedido, Pedido> asyncItemProcessor(TaskExecutor taskExecutor) {
        AsyncItemProcessor<Pedido, Pedido> asyncItemProcessor = new AsyncItemProcessor<>();
        asyncItemProcessor.setDelegate(itemProcessor());
        asyncItemProcessor.setTaskExecutor(taskExecutor);
        return asyncItemProcessor;
    }

    public ItemProcessor<Pedido, Pedido> itemProcessor() {
        return item -> {
            RiscoResponse analiseRisco = restTemplate.getForObject("http://localhost:8080/risk-analysis/{customerId}", RiscoResponse.class, item.getIdCliente());
            if (analiseRisco == null) {
                log.error("[ItemProcessor] Ocorreu um erro ao realizar análise de risco para o pedido {}.", item.getIdPedido());
                return null;
            }
            log.info("[ItemProcessor] Pedido {} analisado com sucesso.", item.getIdPedido());
            item.setPontuacaoRisco(analiseRisco.pontuacaoRisco());
            item.setAprovado(analiseRisco.aprovado());
            return item;
        };
    }
}