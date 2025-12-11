package com.ais.saleportal.configuration;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.vavr.jackson.datatype.VavrModule;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import java.util.List;

@Configuration
@EnableConfigurationProperties(SapAuthProperties.class)
public class WebMvcConfiguration extends WebMvcConfigurationSupport {

   protected void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
      converters.add(myConverter());
      addDefaultHttpMessageConverters(converters);
   }

   @Bean
   public MappingJackson2HttpMessageConverter myConverter() {
      return new MappingJackson2HttpMessageConverter(myObjectMapper());
   }

   @Bean
   public ObjectMapper myObjectMapper() {
      return new ObjectMapper()
         .setSerializationInclusion(Include.NON_ABSENT)
         .registerModule(new JavaTimeModule())
         .registerModule(new VavrModule());
   }

}