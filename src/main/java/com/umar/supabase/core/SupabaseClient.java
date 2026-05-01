package com.umar.supabase.core;

import com.umar.supabase.postgrest.PostgrestClient;
import lombok.Builder;
import lombok.Getter;

/**
 * Main entry point for the Supabase Java SDK.
 * Stores configuration and provides access to submodules.
 */
@Getter
@Builder
public class SupabaseClient {
    private final String supabaseUrl;
    private final String supabaseKey;

    /**
     * Returns a PostgrestClient for building and executing queries.
     */
    public PostgrestClient getPostgrest() {
        return new PostgrestClient(supabaseUrl, supabaseKey);
    }
    // In future, add sub-modules here
    // private final AuthModule auth;
    // private final PostgrestModule db;
}
