# supabase-java-sdk

## Overview
This SDK provides a simple Java client for interacting with Supabase, including PostgREST endpoints. It allows you to perform CRUD operations on your Supabase tables using a fluent API.

## How It Works
- The SDK uses Java's built-in `HttpClient` to communicate with Supabase's RESTful API.
- You can build queries using a chainable interface to select, insert, update, or delete data from your Supabase tables.
- The main entry point is the `PostgrestClient` class.

## Integration Guide

### 1. Add the SDK to Your Project
- Copy the source files from this repository into your Java project under the appropriate package structure (e.g., `com.umar.supabase`).
- Ensure your project uses Java 11 or higher (for `HttpClient`).

### 2. Usage Example
```java
import com.umar.supabase.postgrest.PostgrestClient;

public class Example {
    public static void main(String[] args) throws Exception {
        String supabaseUrl = "https://your-project.supabase.co";
        String supabaseKey = "your-anon-or-service-role-key";
        PostgrestClient client = new PostgrestClient(supabaseUrl, supabaseKey);

        // SELECT example
        String result = client.from("your_table").select("*").execute();
        System.out.println(result);

        // INSERT example
        String jsonData = "{\"column1\":\"value1\",\"column2\":123}";
        String insertResult = client.from("your_table").insert(jsonData).execute();
        System.out.println(insertResult);
    }
}
```

### 3. Supported Operations
- `select(columns)` - Select columns from a table
- `eq(column, value)` - Filter by equality
- `insert(jsonData)` - Insert a new row
- `update(jsonData)` - Update existing rows
- `delete()` - Delete rows
- `execute()` - Execute the built query

### 4. Authentication
- Use your Supabase project's API key (anon or service role) for authentication.

### 5. Notes
- This SDK is a minimal wrapper for Supabase's REST API. For advanced features, refer to the [Supabase REST API docs](https://supabase.com/docs/reference/api/overview).

## License
- Umar

