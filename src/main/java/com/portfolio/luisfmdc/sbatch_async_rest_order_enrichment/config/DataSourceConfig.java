package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.config;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.repository.impl.PedidoRepositoryImpl;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    @Primary
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    @ConfigurationProperties(prefix = "app.datasource")
    public DataSource appDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    public Jdbi jdbi(@Qualifier("appDataSource") DataSource dataSource) {
        return Jdbi.create(dataSource).installPlugin(new SqlObjectPlugin());
    }

    @Bean
    public PedidoRepositoryImpl pedidoRepository(Jdbi jdbi) {
        return jdbi.onDemand(PedidoRepositoryImpl.class);
    }
}