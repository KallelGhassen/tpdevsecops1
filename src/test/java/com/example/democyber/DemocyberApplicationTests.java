package com.example.democyber;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class DemocyberApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private DemocyberApplication application;

    @Test
    void contextLoads() {
        assertNotNull(context, "Le contexte Spring doit etre charge");
    }

    @Test
    void helloReturnsMessage() {
        assertEquals("Hello from Democyber 123 2026!", application.hello());
    }

    @Test
    void mainRuns() {
        assertDoesNotThrow(() ->
            DemocyberApplication.main(new String[] {"--server.port=0"}));
    }
}
