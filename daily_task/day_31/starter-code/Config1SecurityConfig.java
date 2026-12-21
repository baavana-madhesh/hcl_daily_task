// INTENTIONALLY INSECURE TRAINING SAMPLE — DO NOT USE IN PRODUCTION
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http)
        throws Exception {

    return http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            .anyRequest().permitAll()
        )
        .httpBasic(Customizer.withDefaults())
        .build();
}
