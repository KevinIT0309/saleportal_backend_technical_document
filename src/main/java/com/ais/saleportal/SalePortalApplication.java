package com.ais.saleportal;

import com.ais.saleportal.configuration.SapAuthProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableJpaAuditing
@EnableSwagger2
@EnableScheduling
@EnableConfigurationProperties(SapAuthProperties.class)
public class SalePortalApplication {
	public static void main(String[] args) {
		SpringApplication.run(SalePortalApplication.class, args);
	}
}
