package com.aerometal.myapp;

import com.aerometal.myapp.config.AsyncSyncConfiguration;
import com.aerometal.myapp.config.EmbeddedSQL;
import com.aerometal.myapp.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        ProjectWorkItemEmployeeApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.aerometal.myapp.config.JacksonHibernateConfiguration.class,
    }
)
@EmbeddedSQL
public @interface IntegrationTest {}
