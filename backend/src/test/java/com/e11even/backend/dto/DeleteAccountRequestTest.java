package com.e11even.backend.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeleteAccountRequestTest {

    @Test
    void testDeleteAccountRequestConstructor() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        assertNotNull(request);
    }

    @Test
    void testSetAndGetPassword() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        String password = "ConfirmPassword123!";
        
        request.setPassword(password);
        
        assertEquals(password, request.getPassword());
    }

    @Test
    void testNullPassword() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        request.setPassword(null);
        
        assertNull(request.getPassword());
    }

    @Test
    void testEmptyPassword() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        request.setPassword("");
        
        assertEquals("", request.getPassword());
    }

    @Test
    void testPasswordChange() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        request.setPassword("FirstPassword123");
        
        assertEquals("FirstPassword123", request.getPassword());
        
        request.setPassword("SecondPassword456");
        
        assertEquals("SecondPassword456", request.getPassword());
    }

    @Test
    void testLongPassword() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        String longPassword = "X".repeat(200);
        request.setPassword(longPassword);
        
        assertEquals(longPassword, request.getPassword());
    }

    @Test
    void testSpecialCharactersInPassword() {
        DeleteAccountRequest request = new DeleteAccountRequest();
        String passwordWithSpecialChars = "P@ssw0rd!#$%^&*()_+{}[]";
        request.setPassword(passwordWithSpecialChars);
        
        assertEquals(passwordWithSpecialChars, request.getPassword());
    }
}
