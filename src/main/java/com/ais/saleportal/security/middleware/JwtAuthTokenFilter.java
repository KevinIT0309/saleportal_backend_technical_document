package com.ais.saleportal.security.middleware;

import com.ais.saleportal.security.UserDetailServiceHandler;
import com.ais.saleportal.security.jwt.JwtProvider;
import lombok.val;
import org.springframework.core.env.Environment;
import org.springframework.web.filter.OncePerRequestFilter;
import io.vavr.control.Option;
import io.vavr.control.Try;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

public class JwtAuthTokenFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthTokenFilter.class);

    private final JwtProvider jwtProvider;
    private final UserDetailServiceHandler userDetailService;
    private final boolean isLocalProfile;

    public JwtAuthTokenFilter(JwtProvider jwtProvider, UserDetailServiceHandler userDetailService, Environment environment) {
        this.jwtProvider = jwtProvider;
        this.userDetailService = userDetailService;
        this.isLocalProfile = Arrays.asList(environment.getActiveProfiles()).contains("local");
    }

    private Try<String> getJwt(HttpServletRequest httpServletRequest) {

        return Option.of(httpServletRequest.getHeader("Authorization"))
        .toTry(() -> new Exception("Authorization is null"))
        .filter((authHeader) -> authHeader.startsWith("Bearer "))
        .flatMap(authHeader -> {
            return Try.of(() -> {
                return authHeader.replace("Bearer ", "");
            });
        });
    }


    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest,
                                    HttpServletResponse httpServletResponse,
                                    FilterChain filterChain) throws ServletException, IOException {

        if (!isLocalProfile) {
            Try<String> jwt = getJwt(httpServletRequest);
            if (jwt.isSuccess()) {
                if (jwtProvider.validateJwtToken(jwt.get())) {

                    String username = jwtProvider.getUserNameFromJwtToken(jwt.get());

                    UserDetails userDetails = userDetailService.loadUserByUsername(username);
                    val authenticationToken
                       = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));

                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        } else {
            val devUsername = httpServletRequest.getHeader("Dev-Username");

            if (devUsername != null) {
                val userDetails = userDetailService.loadUserByUsername(devUsername);
                val authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                logger.info("{}", authenticationToken);
            }

        }
        filterChain.doFilter(httpServletRequest,httpServletResponse);
    }

}
