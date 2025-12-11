//package com.ais.saleportal.configuration;
//
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//public class PublicResourceConfig implements WebMvcConfigurer {
//
//    private static final String[] CLASSPATH_RESOURCE_LOCATIONS = {
//            "classpath:/resources/",
//            "classpath:/static/",
//            "file:./src/main/resources/public/"
//    };
//
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//
//        registry
//        .addResourceHandler("/resources/**")
//        .addResourceLocations(CLASSPATH_RESOURCE_LOCATIONS);
//
//    }
//}
