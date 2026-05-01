package com.umar.supabase.core;

import com.umar.supabase.postgrest.PostgrestClient;
import org.junit.jupiter.api.*;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SupabaseCrudTest {
    static SupabaseDatabaseFacade db;
    static String table = "users";
    static String testEmail = "testuser@example.com";
    static Map<String, String> readFilter;

    @BeforeAll
    static void setup() {
        String supabaseUrl = "https://kalxrldwnwaoisghjchd.supabase.co";
        String supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImthbHhybGR3bndhb2lzZ2hqY2hkIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzc2NTIzNzEsImV4cCI6MjA5MzIyODM3MX0.kqQwIt96KcN5R6Ntf0pk43-Mx_0ZlQFr3R-Nxx2qCQE";
        PostgrestClient postgrestClient = new PostgrestClient(supabaseUrl, supabaseKey);
        db = new SupabaseDatabaseFacadeImpl(postgrestClient);
        readFilter = new HashMap<>();
        readFilter.put("email", testEmail);
    }

    @Test
    @Order(1)
    void testCreate() throws Exception {
        String newUserJson = "{" +
                "\"email\": \"" + testEmail + "\"," +
                "\"full_name\": \"Test User\"," +
                "\"avatar_url\": \"https://example.com/avatar.png\"}";
        String result = db.create(table, newUserJson);
        assertTrue(result.contains(testEmail));
    }

    @Test
    @Order(2)
    void testRead() throws Exception {
        String result = db.read(table, readFilter);
        assertTrue(result.contains(testEmail));
    }

    @Test
    @Order(3)
    void testUpdate() throws Exception {
        String updateJson = "{" +
                "\"full_name\": \"Updated User\"," +
                "\"avatar_url\": \"https://example.com/updated-avatar.png\"}";
        String result = db.update(table, readFilter, updateJson);
        assertTrue(result.contains("Updated User"));
    }

    @Test
    @Order(4)
    void testDelete() throws Exception {
        String result = db.delete(table, readFilter);
        // The response may be an empty array or confirmation, so just check for no error
        assertFalse(result.toLowerCase().contains("error"));
    }
}
