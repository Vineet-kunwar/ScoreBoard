package com.ScoreBoard.ScoreBoard.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//        TO THE USE OF SPRING SECURITY, WE CAN CONFIGURE THE REQUEST
/*        http.authorizeHttpRequests(httpRequest->{
            httpRequest.requestMatchers("/admin/add-result").authenticated();
            httpRequest.requestMatchers("admin/add-result-submit").authenticated();
            httpRequest.requestMatchers("/view-result").authenticated();
            httpRequest.anyRequest().permitAll();
        });*/

        http.authorizeHttpRequests(httpRequest->{
           httpRequest.requestMatchers("/admin/add-result").authenticated()
                   .requestMatchers("/admin/add-result-submit").authenticated()
                   .requestMatchers("/login").authenticated()
                   .anyRequest().permitAll();
        }
        )
//                .formLogin(Customizer.withDefaults());   without customize the login page
                //form login customization
                .formLogin( formLogin->
                    formLogin.loginPage("/login")
                            .loginProcessingUrl("/do-login")
                            .successForwardUrl("/admin/add-result")
                            .failureUrl("/login?error=true")
                            .permitAll(true)
                )
//                .logout(Customizer.withDefaults());   DEFAULT CUSTOMIZATION WITH THE HELP OF CUSTOMIZER

                .logout(logout->
                         logout.logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll());


//        GET THE OBJECT OF SECURITY FILTER CHAIN
        DefaultSecurityFilterChain build = http.build();
        return build;
    }
}
 