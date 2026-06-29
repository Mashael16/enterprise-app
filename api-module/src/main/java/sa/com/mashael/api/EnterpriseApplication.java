package sa.com.mashael.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
/**
 * The main entry point for the Spring Boot Enterprise Application.
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class EnterpriseApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseApplication.class, args);
    }
}