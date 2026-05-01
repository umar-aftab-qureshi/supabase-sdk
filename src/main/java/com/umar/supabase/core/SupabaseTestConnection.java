package com.umar.supabase.core;

public class SupabaseTestConnection {
    public static void main(String[] args) {
        // Replace with your actual Supabase URL and Key for testing
        String supabaseUrl = "https://kalxrldwnwaoisghjchd.supabase.co";  // /rest/v1/
        String supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImthbHhybGR3bndhb2lzZ2hqY2hkIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzc2NTIzNzEsImV4cCI6MjA5MzIyODM3MX0.kqQwIt96KcN5R6Ntf0pk43-Mx_0ZlQFr3R-Nxx2qCQE";

        SupabaseClient client = SupabaseClient.builder()
                .supabaseUrl(supabaseUrl)
                .supabaseKey(supabaseKey)
                .build();

        try {
            String result = client.getPostgrest()
                    .from("users")
                    .select("*")
                    .execute();
            System.out.println("Supabase Response: " + result);
        } catch (Exception e) {
            System.err.println("Error connecting to Supabase: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

