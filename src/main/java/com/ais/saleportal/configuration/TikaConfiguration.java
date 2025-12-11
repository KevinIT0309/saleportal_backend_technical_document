package com.ais.saleportal.configuration;

import org.apache.tika.Tika;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TikaConfiguration {

   // Nthoang: We would assume Tika object is generally thread-safe
   // https://stackoverflow.com/questions/10190980/spring-tika-integration-is-my-approach-thread-safe
   @Bean
   public Tika tikaService() {
        return new Tika();
    }

}
