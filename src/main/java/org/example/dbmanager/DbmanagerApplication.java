package org.example.dbmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
public class DbmanagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DbmanagerApplication.class, args);
    }

}
