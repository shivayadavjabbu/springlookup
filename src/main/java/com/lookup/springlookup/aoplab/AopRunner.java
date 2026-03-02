package com.lookup.springlookup.aoplab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AopRunner implements CommandLineRunner {

    private final AopTestService service;

    public AopRunner(AopTestService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        service.executeTask();
    }
}