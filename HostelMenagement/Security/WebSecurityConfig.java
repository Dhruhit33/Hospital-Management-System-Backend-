package com.example.me.HostelMenagement.Security;

import com.example.me.HostelMenagement.entity.type.RoleType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import static com.example.me.HostelMenagement.entity.type.PermsionType.*;
import static com.example.me.HostelMenagement.entity.type.RoleType.*;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
@Slf4j
@EnableMethodSecurity
public class WebSecurityConfig {
    private final PasswordEncoder passwordEncoder;
    //authontication (doctor,)




//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity HttpSecurity)throws Exception {//formLogin(formConfig -> formConfig.) for config login form
//        HttpSecurity
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/public/**","/auth/**").permitAll()
//                        .requestMatchers("/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/doctor/**").hasRole( "DOCTOR")
//                        .anyRequest().authenticated()
//                )
//                .httpBasic(Customizer.withDefaults());
////                .formLogin(Customizer.withDefaults());
//        return HttpSecurity.build();
//    }//all request public



private final JwtAuthFilter jwtAuthFilter;
private final OauthSuccessHendeler oAuth2SuccessHandler;

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http, HandlerExceptionResolver handlerExceptionResolver) throws Exception {

    http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/auth/**","/public/**").permitAll()
                    .requestMatchers(HttpMethod.DELETE, "/admin/**").hasAllAuthorities(APPOINTMENT_DELETE.name(),USER_MANAGE.name())
                    .requestMatchers("/admin/**").hasRole(ADMIN.name())
                    .requestMatchers("/doctor/**").hasAnyRole(DOCTOR.name(), ADMIN.name())
                    .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            .oauth2Login(oauth2 -> oauth2
                    .failureHandler((request, response, exception) -> {
                        log.error("OAuth2 error: {}", exception.getMessage());
                        handlerExceptionResolver.resolveException(request,response,null,exception);
                    })
                    .successHandler(oAuth2SuccessHandler)
            )
            .exceptionHandling(httpSecurityExceptionHandlingConfigurer -> {
                httpSecurityExceptionHandlingConfigurer.accessDeniedHandler((request, response, accessDeniedException) -> {
                    handlerExceptionResolver.resolveException(request,response,null,accessDeniedException);
                });
            })
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

    return http.build();
}




    //diffrent request authontication (some request public

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

//    @Bean
//    public PasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }


}
