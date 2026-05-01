package com.umar.supabase.core;

import com.umar.supabase.postgrest.PostgrestClient;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Implementation of SupabaseDatabaseFacade using PostgrestClient.
 */
public class SupabaseDatabaseFacadeImpl implements SupabaseDatabaseFacade {
    private final PostgrestClient postgrestClient;

    public SupabaseDatabaseFacadeImpl(PostgrestClient postgrestClient) {
        this.postgrestClient = postgrestClient;
    }

    @Override
    public String create(String table, String jsonData) throws Exception {
        return postgrestClient.from(table).insert(jsonData).execute();
    }

    @Override
    public String read(String table, Map<String, String> filters) throws Exception {
        PostgrestClient builder = postgrestClient.from(table);
        if (filters != null && !filters.isEmpty()) {
            for (Map.Entry<String, String> entry : filters.entrySet()) {
                builder = builder.eq(entry.getKey(), entry.getValue());
            }
        }
        return builder.select("*").execute();
    }

    @Override
    public String update(String table, Map<String, String> filters, String jsonData) throws Exception {
        PostgrestClient builder = postgrestClient.from(table);
        if (filters != null && !filters.isEmpty()) {
            for (Map.Entry<String, String> entry : filters.entrySet()) {
                builder = builder.eq(entry.getKey(), entry.getValue());
            }
        }
        return builder.update(jsonData).execute();
    }

    @Override
    public String delete(String table, Map<String, String> filters) throws Exception {
        PostgrestClient builder = postgrestClient.from(table);
        if (filters != null && !filters.isEmpty()) {
            for (Map.Entry<String, String> entry : filters.entrySet()) {
                builder = builder.eq(entry.getKey(), entry.getValue());
            }
        }
        return builder.delete().execute();
    }
}

