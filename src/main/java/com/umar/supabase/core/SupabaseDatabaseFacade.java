package com.umar.supabase.core;

import java.util.Map;

/**
 * Facade interface for performing CRUD operations on Supabase tables.
 */
public interface SupabaseDatabaseFacade {
    /**
     * Insert a new record into the table.
     * @param table Table name
     * @param jsonData JSON string representing the record
     * @return API response as JSON string
     */
    String create(String table, String jsonData) throws Exception;

    /**
     * Read records from the table with optional filters.
     * @param table Table name
     * @param filters Map of column to value for filtering (can be null)
     * @return API response as JSON string
     */
    String read(String table, Map<String, String> filters) throws Exception;

    /**
     * Update records in the table matching filters.
     * @param table Table name
     * @param filters Map of column to value for filtering
     * @param jsonData JSON string representing the new data
     * @return API response as JSON string
     */
    String update(String table, Map<String, String> filters, String jsonData) throws Exception;

    /**
     * Delete records from the table matching filters.
     * @param table Table name
     * @param filters Map of column to value for filtering
     * @return API response as JSON string
     */
    String delete(String table, Map<String, String> filters) throws Exception;
}

