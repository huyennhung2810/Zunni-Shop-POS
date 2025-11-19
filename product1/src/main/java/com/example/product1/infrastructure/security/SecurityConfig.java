package com.example.product1.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Kích hoạt CORS (Sử dụng CorsConfigurationSource ở trên)
                .cors(Customizer.withDefaults())

                // 2. Vô hiệu hóa CSRF (Cần thiết cho RESTful API không có phiên)
                .csrf(AbstractHttpConfigurer::disable)

                // 3. Kích hoạt HTTP Basic Authentication (Do frontend sử dụng Basic Auth)
                .httpBasic(Customizer.withDefaults())

                // 4. Cấu hình ủy quyền (cho phép tất cả các request)
                // Lưu ý: Trong môi trường thực tế, bạn nên dùng .anyRequest().authenticated()
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());

        // CHỈ GỌI .build() MỘT LẦN DUY NHẤT VÀ TRẢ VỀ KẾT QUẢ.
        return http.build();
    }
}