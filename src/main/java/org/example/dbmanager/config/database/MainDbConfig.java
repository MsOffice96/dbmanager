package org.example.dbmanager.config.database;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = "org.example.dbmanager.repository.main",
    entityManagerFactoryRef = "mainEntityManagerFactory",
    transactionManagerRef = "mainTransactionManager"
)
public class MainDbConfig {

    private final DialectUtil dialectUtil;

    public MainDbConfig(DialectUtil dialectUtil) {
        this.dialectUtil = dialectUtil;
    }

    // DataSource
    @Primary
    @Bean(name = "mainDataSource")
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource alphaDataSource(){
        return DataSourceBuilder.create().type(HikariDataSource.class).build();
    }

    // EntityManager
    @Primary
    @Bean(name = "mainEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean alphaEntityManger(
            @Qualifier("mainDataSource") DataSource dataSource,
            EntityManagerFactoryBuilder builder
    ){
        String driverClassName = ((HikariDataSource) dataSource).getDriverClassName();
        Map<String, String> dialect = dialectUtil.getDialect(driverClassName);
        return builder.dataSource(dataSource)
                .packages("org.example.dbmanager.model.entity.main")
                .properties(dialect)
                .build();
    }

    // TransactionManager
    @Primary
    @Bean(name = "mainTransactionManager")
    public PlatformTransactionManager alphaTransactionManager(
            @Qualifier("mainEntityManagerFactory") EntityManagerFactory emf
    ) {
        return new JpaTransactionManager(emf);
    }
}
