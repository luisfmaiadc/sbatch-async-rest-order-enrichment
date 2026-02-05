package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.step;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.Pedido;
import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.reader.OrderEnrichmentReader;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.integration.async.AsyncItemProcessor;
import org.springframework.batch.integration.async.AsyncItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.concurrent.Future;

@Configuration
public class StepConfig {

    @Value("${app.batch.chunk-size}")
    private int chunkSize;

    @Bean
    public Step orderEnrichmentStep(JobRepository jobRepository,
                                    PlatformTransactionManager transactionManager,
                                    OrderEnrichmentReader orderEnrichmentReader,
                                    AsyncItemProcessor<Pedido, Pedido> asyncItemProcessor,
                                    AsyncItemWriter<Pedido> asyncItemWriter) {
        return new StepBuilder("orderEnrichmentStep", jobRepository)
                .<Pedido, Future<Pedido>>chunk(chunkSize, transactionManager)
                .reader(orderEnrichmentReader)
                .processor(asyncItemProcessor)
                .writer(asyncItemWriter)
                .build();
    }
}