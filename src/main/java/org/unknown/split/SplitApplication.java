package org.unknown.split;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
public class SplitApplication {

    public static void main(String[] args) {
        SpringApplication.run(SplitApplication.class, args);
    }

}
