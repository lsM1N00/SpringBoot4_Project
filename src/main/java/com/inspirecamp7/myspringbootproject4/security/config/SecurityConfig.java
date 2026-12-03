package com.inspirecamp7.myspringbootproject4.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
//웹 시큐리티(인증) 활성화
@EnableWebSecurity
//Method 시큐리티(권한체크) 활성화
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        //BCryptPasswordEncoder() 비밀번호를 복화할 수 없는 단방향 해시 방식으로 볂환하는 클래스(BCrypt 해시 알고리즘 기반)
        return new BCryptPasswordEncoder();
    }

    //UserDetailsService 인터페이스를 구현한 클래스가 InMemoryUserDetailsManager
    //인증처리 될때 InMemoryUserDetailsManager의 UserDetails 리턴타입인 loadUserByUserName(username) 메서드가 호출된다.
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        //ADMIN Role
        UserDetails admin = User.withUsername("adminboot")
                .password(encoder.encode("pwd1"))
                .roles("ADMIN")
                .build();
        //user Role
        UserDetails user = User.withUsername("userboot")
                .password(encoder.encode("pwd2"))
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(admin, user);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                    //"/api/users/welcome" 경로는 인증없이 접근 가능
                    auth.requestMatchers("/api/users/welcome").permitAll()
                            //"/api/users/**" 경로는 인증을 해야만 접근 가능
                            .requestMatchers("/api/users/**").authenticated();
                })
                .formLogin(withDefaults())
                .build();
    }
}
