package com.umar.supabase.core;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SupabaseClient {
    private final String supabaseUrl;
    private final String supabaseKey;
    // In future, add sub-modules here
    // private final AuthModule auth;
    // private final PostgrestModule db;
}
