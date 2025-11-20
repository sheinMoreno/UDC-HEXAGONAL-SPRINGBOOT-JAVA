package co.edu.udec.smoreno.hexagonal;

import co.edu.udec.smoreno.hexagonal.adapter.rest.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
@EnableConfigurationProperties(JwtProperties.class)
public class SmorenoHexagonalApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmorenoHexagonalApplication.class, args);
    }
}
