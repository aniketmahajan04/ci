package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class HelloControllerTest {
    @Test
    void returnsGreeting() {
        assertEquals("Hello CI/CD", new HelloController().hello());
    }

}
