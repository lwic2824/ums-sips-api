package com.sysco.umssips.api.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.LazyConnectionDataSourceProxy;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.Map;

@Configuration
public class DataSourceConfig {

    private final DataSourcePropertiesConfig properties;

    public DataSourceConfig(DataSourcePropertiesConfig properties) {
        this.properties = properties;
    }

    @Bean
    public DataSource writerDataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl(properties.getWriter().getUrl());
        ds.setUsername(properties.getWriter().getUsername());
        ds.setPassword(properties.getWriter().getPassword());
        ds.setDriverClassName(properties.getWriter().getDriverClassName());
        return ds;
    }

    @Bean
    @ConditionalOnProperty(name = "app.datasource.routing-enabled", havingValue = "true")
    public DataSource readerDataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl(properties.getReader().getUrl());
        ds.setUsername(properties.getReader().getUsername());
        ds.setPassword(properties.getReader().getPassword());
        ds.setDriverClassName(properties.getReader().getDriverClassName());
        return ds;
    }

    @Bean
    @Primary
    @ConditionalOnProperty(name = "app.datasource.routing-enabled", havingValue = "true")
    public DataSource routingDataSource() {
        TransactionRoutingDataSource routing = new TransactionRoutingDataSource();
        routing.setTargetDataSources(Map.of(
                "writer", writerDataSource(),
                "reader", readerDataSource()
        ));
        routing.setDefaultTargetDataSource(writerDataSource());
        return new LazyConnectionDataSourceProxy(routing);
    }

    @Bean
    @Primary
    @ConditionalOnProperty(name = "app.datasource.routing-enabled", havingValue = "false", matchIfMissing = true)
    public DataSource writerOnlyDataSource() {
        return new LazyConnectionDataSourceProxy(writerDataSource());
    }
}

