package com.example.demoapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {
    @Test
    void returnsGreeting() {
        assertEquals("Hello, Sinh!", new HelloController().hello("Sinh"));
    }

    @Test
    void defaultName() {
        assertEquals("Hello, world!", new HelloController().hello("world"));
    }
}