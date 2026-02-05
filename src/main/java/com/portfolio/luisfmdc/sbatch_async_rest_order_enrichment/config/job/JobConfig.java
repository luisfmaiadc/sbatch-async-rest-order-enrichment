package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config.job;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JobConfig {

    @Bean
    public Job orderEnrichmentJob(JobRepository jobRepository, Step orderEnrichmentStep) {
        return new JobBuilder("orderEnrichmentJob", jobRepository)
                .start(orderEnrichmentStep)
                .incrementer(new RunIdIncrementer())
                .build();
    }
}