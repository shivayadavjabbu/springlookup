package com.lookup.springlookup.aoplab;

import org.springframework.stereotype.Service;

@Service
public class AopTestService {

    @TrackExecution
    public void executeTask() throws InterruptedException {

        Thread.sleep(500);

        System.out.println("Business logic executed");
    }
}