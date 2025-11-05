    package com.example.SmartTutor.Config;

    import com.example.SmartTutor.filter.JwtAuthFilter;
    import lombok.RequiredArgsConstructor;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.http.HttpMethod;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
    import org.springframework.security.config.annotation.web.builders.HttpSecurity;
    import org.springframework.web.cors.CorsConfiguration;
    import org.springframework.web.cors.CorsConfigurationSource;
    import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
    import org.springframework.security.web.SecurityFilterChain;
    import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

    @Configuration
    @RequiredArgsConstructor
    public class SecurityConfig {

        private final JwtAuthFilter jwtAuthFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http.csrf(csrf -> csrf.disable())
                    .cors(cors -> {})
                    .authorizeHttpRequests(auth -> auth
                            // Swagger endpoints
                            .requestMatchers(
                                    "/swagger-ui/**",
                                    "/v3/api-docs/**",
                                    "/swagger-resources/**",
                                    "/webjars/**"
                            ).permitAll()

                            // Auth endpoints
                            .requestMatchers(
                                    "/api/auth/login",
                                    "/api/auth/forgot-password",
                                    "/api/auth/reset-password"
                            ).permitAll()

                            .requestMatchers("/api/subjects/*/*/lessons").hasAuthority("ADMIN")
                            .requestMatchers("/api/subjects/*/*/lessons/*").hasAuthority("ADMIN")


                            .requestMatchers("/api/students/register").permitAll()

                            // everything else requires authentication
                            .anyRequest().authenticated()
                    )
                    // JWT filter
                    .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
            return config.getAuthenticationManager();
        }

        @Bean
        public CorsConfigurationSource corsConfigurationSource() {
            CorsConfiguration configuration = new CorsConfiguration();
            // Allow localhost flutter web dev ports
            configuration.setAllowedOriginPatterns(java.util.List.of(
                    "http://localhost:*",
                    "http://127.0.0.1:*"
            ));
            configuration.setAllowedMethods(java.util.List.of(
                    HttpMethod.GET.name(), HttpMethod.POST.name(), HttpMethod.PUT.name(),
                    HttpMethod.PATCH.name(), HttpMethod.DELETE.name(), HttpMethod.OPTIONS.name()
            ));
            configuration.setAllowedHeaders(java.util.List.of(
                    "Authorization", "Content-Type", "Accept"
            ));
            configuration.setAllowCredentials(true);

            UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
            source.registerCorsConfiguration("/**", configuration);
            return source;
        }
    }


