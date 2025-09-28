package org.example.dbmanager.config.database;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
        basePackages = "org.example.dbmanager.repository.beta",
        entityManagerFactoryRef = "betaEntityManagerFactory",
        transactionManagerRef = "betaTransactionManager"
)
@RequiredArgsConstructor
public class BetaDbConfig {
    private final DialectUtil dialectUtil;

    // DataSource
    @Bean(name = "betaDataSource")
    @ConfigurationProperties(prefix = "betadb.datasource")
    public DataSource betaDataSource(){
        return DataSourceBuilder.create().build();
    }

    // EntityManager
    @Bean(name = "betaEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean betaEntityManager(
            EntityManagerFactoryBuilder builder,
            @Qualifier("betaDataSource") DataSource dataSource
    ){
        String driverClassName = ((HikariDataSource) dataSource).getDriverClassName();
        Map<String, String> dialect = dialectUtil.getDialect(driverClassName);
        return builder.dataSource(dataSource)
                .packages("org.example.dbmanager.model.entity.beta")
                .properties(dialect)
                .build();
    }

    // TransactionManager
    @Bean(name = "betaTransactionManager")
    public PlatformTransactionManager betaTransactionManager(
            @Qualifier("betaEntityManagerFactory") EntityManagerFactory emf
    ){
        return new JpaTransactionManager(emf);
    }


}
