package org.example.dbmanager.config.database;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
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
        basePackages = "org.example.dbmanager.repository.oracle",
        entityManagerFactoryRef = "oracleEntityManagerFactory",
        transactionManagerRef = "oracleTransactionManager"
)
public class OracleDbConfig {
    private final DialectUtil dialectUtil;

    public OracleDbConfig(DialectUtil dialectUtil) {
        this.dialectUtil = dialectUtil;
    }

    @Bean(name = "oracleDataSource")
    @ConfigurationProperties(prefix = "oracledb.datasource")
    public DataSource oracleDataSource(){
        return DataSourceBuilder.create().type(HikariDataSource.class).build();
    }

    @Bean(name = "oracleEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean oracleEntityManager(
            @Qualifier("oracleDataSource") DataSource dataSource,
            EntityManagerFactoryBuilder builder
    ) {
        String driverClassName = ((HikariDataSource) dataSource).getDriverClassName();
        Map<String, String> dialect = dialectUtil.getDialect(driverClassName);
        return builder.dataSource(dataSource)
                .packages("org.example.dbmanager.model.entity.oracle")
                .properties(dialect)
                .build();
    }

    @Bean(name = "oracleTransactionManager")
    public PlatformTransactionManager oracleTransactionManger(
            @Qualifier("oracleEntityManagerFactory") EntityManagerFactory emf
    ) {
        return new JpaTransactionManager(emf);
    }

}
