package com.e11even.backend.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    @Test
    void testLoginRequestConstructor() {
        LoginRequest request = new LoginRequest();
        assertNotNull(request);
    }

    @Test
    void testSetAndGetEmail() {
        LoginRequest request = new LoginRequest();
        String email = "user@example.com";
        
        request.setEmail(email);
        
        assertEquals(email, request.getEmail());
    }

    @Test
    void testSetAndGetPassword() {
        LoginRequest request = new LoginRequest();
        String password = "SecurePassword123!";
        
        request.setPassword(password);
        
        assertEquals(password, request.getPassword());
    }

    @Test
    void testMultipleSettersAndGetters() {
        LoginRequest request = new LoginRequest();
        String email = "test@mail.com";
        String password = "pass123";
        
        request.setEmail(email);
        request.setPassword(password);
        
        assertEquals(email, request.getEmail());
        assertEquals(password, request.getPassword());
    }

    @Test
    void testNullEmail() {
        LoginRequest request = new LoginRequest();
        request.setEmail(null);
        
        assertNull(request.getEmail());
    }

    @Test
    void testNullPassword() {
        LoginRequest request = new LoginRequest();
        request.setPassword(null);
        
        assertNull(request.getPassword());
    }

    @Test
    void testEmptyStrings() {
        LoginRequest request = new LoginRequest();
        request.setEmail("");
        request.setPassword("");
        
        assertEquals("", request.getEmail());
        assertEquals("", request.getPassword());
    }
}
