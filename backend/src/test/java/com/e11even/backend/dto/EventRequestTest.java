package com.e11even.backend.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class EventRequestTest {

    @Test
    void testEventRequestConstructor() {
        EventRequest request = new EventRequest();
        assertNotNull(request);
    }

    @Test
    void testSetAndGetTitle() {
        EventRequest request = new EventRequest();
        String title = "Tech Conference 2026";
        
        request.setTitle(title);
        
        assertEquals(title, request.getTitle());
    }

    @Test
    void testSetAndGetDescription() {
        EventRequest request = new EventRequest();
        String description = "A great tech event";
        
        request.setDescription(description);
        
        assertEquals(description, request.getDescription());
    }

    @Test
    void testSetAndGetDate() {
        EventRequest request = new EventRequest();
        LocalDateTime date = LocalDateTime.now().plusDays(10);
        
        request.setDate(date);
        
        assertEquals(date, request.getDate());
    }

    @Test
    void testSetAndGetLocation() {
        EventRequest request = new EventRequest();
        String location = "Campus Lyon";
        
        request.setLocation(location);
        
        assertEquals(location, request.getLocation());
    }

    @Test
    void testSetAndGetCity() {
        EventRequest request = new EventRequest();
        String city = "Lyon";
        
        request.setCity(city);
        
        assertEquals(city, request.getCity());
    }

    @Test
    void testSetAndGetImageUrl() {
        EventRequest request = new EventRequest();
        String imageUrl = "https://example.com/image.jpg";
        
        request.setImageUrl(imageUrl);
        
        assertEquals(imageUrl, request.getImageUrl());
    }

    @Test
    void testSetAndGetPrice() {
        EventRequest request = new EventRequest();
        Double price = 25.50;
        
        request.setPrice(price);
        
        assertEquals(price, request.getPrice());
    }

    @Test
    void testSetAndGetMaxParticipants() {
        EventRequest request = new EventRequest();
        Integer maxParticipants = 100;
        
        request.setMaxParticipants(maxParticipants);
        
        assertEquals(maxParticipants, request.getMaxParticipants());
    }

    @Test
    void testSetAndGetCategory() {
        EventRequest request = new EventRequest();
        String category = "Technology";
        
        request.setCategory(category);
        
        assertEquals(category, request.getCategory());
    }

    @Test
    void testSetAndGetOnline() {
        EventRequest request = new EventRequest();
        
        request.setOnline(true);
        assertTrue(request.isOnline());
        
        request.setOnline(false);
        assertFalse(request.isOnline());
    }

    @Test
    void testCompleteEventRequest() {
        EventRequest request = new EventRequest();
        LocalDateTime date = LocalDateTime.now().plusDays(5);
        
        request.setTitle("Java Workshop");
        request.setDescription("Learn Java");
        request.setDate(date);
        request.setLocation("Room 101");
        request.setCity("Paris");
        request.setImageUrl("https://example.com/java.jpg");
        request.setPrice(15.0);
        request.setMaxParticipants(50);
        request.setCategory("Programming");
        request.setOnline(false);
        
        assertEquals("Java Workshop", request.getTitle());
        assertEquals("Learn Java", request.getDescription());
        assertEquals(date, request.getDate());
        assertEquals("Room 101", request.getLocation());
        assertEquals("Paris", request.getCity());
        assertEquals("https://example.com/java.jpg", request.getImageUrl());
        assertEquals(15.0, request.getPrice());
        assertEquals(50, request.getMaxParticipants());
        assertEquals("Programming", request.getCategory());
        assertFalse(request.isOnline());
    }

    @Test
    void testNullValues() {
        EventRequest request = new EventRequest();
        request.setTitle(null);
        request.setDescription(null);
        request.setDate(null);
        request.setLocation(null);
        request.setCity(null);
        request.setImageUrl(null);
        request.setPrice(null);
        request.setMaxParticipants(null);
        request.setCategory(null);
        
        assertNull(request.getTitle());
        assertNull(request.getDescription());
        assertNull(request.getDate());
        assertNull(request.getLocation());
        assertNull(request.getCity());
        assertNull(request.getImageUrl());
        assertNull(request.getPrice());
        assertNull(request.getMaxParticipants());
        assertNull(request.getCategory());
    }

    @Test
    void testOnlineEvent() {
        EventRequest request = new EventRequest();
        request.setOnline(true);
        request.setLocation(null);
        
        assertTrue(request.isOnline());
        assertNull(request.getLocation());
    }

    @Test
    void testFreeEvent() {
        EventRequest request = new EventRequest();
        request.setPrice(0.0);
        
        assertEquals(0.0, request.getPrice());
    }
}
