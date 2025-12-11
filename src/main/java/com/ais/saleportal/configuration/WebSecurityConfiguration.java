package com.ais.saleportal.configuration;

import com.ais.saleportal.security.UserDetailServiceHandler;
import com.ais.saleportal.security.exception.CustomAuthenticationFailureHandler;
import com.ais.saleportal.security.exception.UnauthorizedEntryPoint;
import com.ais.saleportal.security.jwt.JwtProvider;
import com.ais.saleportal.security.middleware.JwtAuthEntryPoint;
import com.ais.saleportal.security.middleware.JwtAuthTokenFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
/*
 *** Created by DuyKhanh on : 01/11/2020
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true) // Providers AOP Security, Enable : @PreAuthorize, @PostAuthorize
public class WebSecurityConfiguration extends WebSecurityConfigurerAdapter {

    private final UserDetailServiceHandler userDetailService;
    private final JwtAuthEntryPoint unauthorizedHandler;
    private final UnauthorizedEntryPoint unauthorizedEntryPoint;
    private final JwtProvider jwtProvider;
    private final Environment environment;

    public WebSecurityConfiguration(UserDetailServiceHandler userDetailService, JwtAuthEntryPoint unauthorizedHandler, UnauthorizedEntryPoint unauthorizedEntryPoint, JwtProvider jwtProvider, Environment environment) {
        this.userDetailService = userDetailService;
        this.unauthorizedHandler = unauthorizedHandler;
        this.unauthorizedEntryPoint = unauthorizedEntryPoint;
        this.jwtProvider = jwtProvider;
        this.environment = environment;
    }

    @Override
    public void configure(WebSecurity web) throws Exception {
        web.ignoring().antMatchers("/v2/api-docs",
                "/resources/public/**",
                "/configuration/ui",
                "/swagger-resources/**",
                "/configuration/security",
                "/swagger-ui.html",
                "/webjars/**");
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http

//            .antMatcher("/api/v1/ssi/*").authorizeRequests().and().httpBasic()
//            .and()
            .antMatcher("/api/v1/sap/**").authorizeRequests().and().httpBasic()

                .and()
            .cors()
            .and().csrf().disable()
            .authorizeRequests()
            .antMatchers("/api/v1/auth/**").permitAll()
            .antMatchers("/api/v1/file/**").authenticated()
            .anyRequest().authenticated()
            .and()
            .exceptionHandling().authenticationEntryPoint(unauthorizedHandler)
            .and()

            //TODO : Control Session
            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .maximumSessions(1);

        http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);

    }

    @Override
    protected void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
        authenticationManagerBuilder
            .userDetailsService(userDetailService)
            .passwordEncoder(passwordEncoder());
        authenticationManagerBuilder.inMemoryAuthentication()
                .passwordEncoder(new BCryptPasswordEncoder())
                .withUser("sap_user")
                .password(passwordEncoder().encode("sap_password"))
                .roles("SALE_ADMIN");
    }

    @Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return new CustomAuthenticationFailureHandler();
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public JwtAuthTokenFilter authenticationJwtTokenFilter() {
        return new JwtAuthTokenFilter(jwtProvider, userDetailService, environment);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
