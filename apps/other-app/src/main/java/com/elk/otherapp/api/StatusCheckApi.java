package com.elk.otherapp.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Random;

@RestController
@Slf4j
@RequestMapping("/api")
public class StatusCheckApi {
    private final Random random = new SecureRandom();

    @GetMapping("/status-check")
    public String checkStatus() {
        log.info("Request for Status Check");
        long sleepTime = random.nextLong(10000);
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Status with sleep-time: " + sleepTime;
    }
}
