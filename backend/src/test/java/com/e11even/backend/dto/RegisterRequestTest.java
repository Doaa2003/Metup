package com.e11even.backend.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {

    @Test
    void testRegisterRequestConstructor() {
        RegisterRequest request = new RegisterRequest();
        assertNotNull(request);
    }

    @Test
    void testSetAndGetFirstName() {
        RegisterRequest request = new RegisterRequest();
        String firstName = "John";
        
        request.setFirstName(firstName);
        
        assertEquals(firstName, request.getFirstName());
    }

    @Test
    void testSetAndGetLastName() {
        RegisterRequest request = new RegisterRequest();
        String lastName = "Doe";
        
        request.setLastName(lastName);
        
        assertEquals(lastName, request.getLastName());
    }

    @Test
    void testSetAndGetEmail() {
        RegisterRequest request = new RegisterRequest();
        String email = "john.doe@example.com";
        
        request.setEmail(email);
        
        assertEquals(email, request.getEmail());
    }

    @Test
    void testSetAndGetPassword() {
        RegisterRequest request = new RegisterRequest();
        String password = "SecurePassword123!";
        
        request.setPassword(password);
        
        assertEquals(password, request.getPassword());
    }

    @Test
    void testCompleteRegistration() {
        RegisterRequest request = new RegisterRequest();
        request.setFirstName("Alice");
        request.setLastName("Smith");
        request.setEmail("alice@example.com");
        request.setPassword("Secure@123");
        
        assertEquals("Alice", request.getFirstName());
        assertEquals("Smith", request.getLastName());
        assertEquals("alice@example.com", request.getEmail());
        assertEquals("Secure@123", request.getPassword());
    }

    @Test
    void testNullValues() {
        RegisterRequest request = new RegisterRequest();
        request.setFirstName(null);
        request.setLastName(null);
        request.setEmail(null);
        request.setPassword(null);
        
        assertNull(request.getFirstName());
        assertNull(request.getLastName());
        assertNull(request.getEmail());
        assertNull(request.getPassword());
    }

    @Test
    void testEmptyStrings() {
        RegisterRequest request = new RegisterRequest();
        request.setFirstName("");
        request.setLastName("");
        request.setEmail("");
        request.setPassword("");
        
        assertEquals("", request.getFirstName());
        assertEquals("", request.getLastName());
        assertEquals("", request.getEmail());
        assertEquals("", request.getPassword());
    }
}
