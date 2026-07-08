package com.sysco.umssips.api;

import com.sysco.ifg.auth.service.IntrospectionService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

/**
 * Basic integration test to verify the Spring Boot application context loads.
 */
@SpringBootTest
@TestPropertySource(properties = {
        "app.datasource.writer.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
        "app.datasource.writer.username=sa",
        "app.datasource.writer.password=",
        "app.datasource.writer.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "app.datasource.routing-enabled=false",
        "auth.introspection.mode=local",
        "spring.config.import="
})
class ApplicationTests {

    @MockitoBean
    private IntrospectionService introspectionService;

    @Test
    void contextLoads() {
        // Application context loads without errors
    }
}