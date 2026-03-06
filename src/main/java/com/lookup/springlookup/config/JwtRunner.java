package com.lookup.springlookup.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class JwtRunner implements CommandLineRunner {

    private final JwtService jwtService;

    public JwtRunner(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void run(String... args) {
        jwtService.printConfig();
    }
}
