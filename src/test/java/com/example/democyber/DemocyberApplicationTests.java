package com.example.democyber;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class DemocyberApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {
        assertNotNull(context, "Le contexte Spring doit être chargé");
    }

    @Test
    void mainRuns() {
        assertDoesNotThrow(() ->
            DemocyberApplication.main(new String[] {"--server.port=0"}));
    }
}