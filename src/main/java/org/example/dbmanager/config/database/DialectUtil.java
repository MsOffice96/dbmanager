package org.example.dbmanager.config.database;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class DialectUtil {
    private final Map<String, String> dialectMap = new HashMap<>();

    public DialectUtil(){
        dialectMap.put("oracle.jdbc.OracleDriver", "org.hibernate.dialect.OracleDialect");
        dialectMap.put("org.mariadb.jdbc.Driver", "org.hibernate.dialect.MariaDBDialect");
        dialectMap.put("com.mysql.cj.jdbc.Driver", "org.hibernate.dialect.MySQLDialect");
        dialectMap.put("com.microsoft.sqlserver.jdbc.SQLServerDriver", "org.hibernate.dialect.SQLServerDialect");
        dialectMap.put("org.postgresql.Driver", "org.hibernate.dialect.PostgreSQLDialect");
    }

    public Map<String,String> getDialect(String driverClass){
        return Map.of("hibernate.dialect", dialectMap.get(driverClass));
    }
}
