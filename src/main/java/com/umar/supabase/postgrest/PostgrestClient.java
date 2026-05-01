package com.umar.supabase.postgrest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Basic Postgrest client for building and executing queries against Supabase tables.
 */
public class PostgrestClient {
    private final String supabaseUrl;
    private final String supabaseKey;
    private String table;
    private String columns = "*";
    private StringBuilder filters = new StringBuilder();
    private String method = "GET";
    private String body = null;

    public PostgrestClient(String supabaseUrl, String supabaseKey) {
        this.supabaseUrl = supabaseUrl;
        this.supabaseKey = supabaseKey;
    }

    public PostgrestClient from(String table) {
        this.table = table;
        this.filters = new StringBuilder();
        this.method = "GET";
        this.body = null;
        return this;
    }

    public PostgrestClient select(String columns) {
        this.columns = columns;
        this.method = "GET";
        return this;
    }

    public PostgrestClient eq(String column, String value) {
        if (filters.length() > 0) filters.append("&");
        filters.append(column).append("=eq.").append(value);
        return this;
    }

    public PostgrestClient insert(String jsonData) {
        this.method = "POST";
        this.body = jsonData;
        return this;
    }

    public PostgrestClient update(String jsonData) {
        this.method = "PATCH";
        this.body = jsonData;
        return this;
    }

    public PostgrestClient delete() {
        this.method = "DELETE";
        return this;
    }

    public String execute() throws IOException, InterruptedException {
        StringBuilder urlBuilder = new StringBuilder(String.format("%s/rest/v1/%s", supabaseUrl, table));
        if (method.equals("GET") && columns != null) {
            urlBuilder.append("?select=").append(columns);
        }
        if (filters.length() > 0) {
            if (urlBuilder.toString().contains("?")) {
                urlBuilder.append("&");
            } else {
                urlBuilder.append("?");
            }
            urlBuilder.append(filters);
        }
        HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                .uri(URI.create(urlBuilder.toString()))
                .header("apikey", supabaseKey)
                .header("Authorization", "Bearer " + supabaseKey)
                .header("Accept", "application/json");
        if (method.equals("POST")) {
            requestBuilder.header("Content-Type", "application/json");
            requestBuilder.header("Prefer", "return=representation");
            requestBuilder.method(method, HttpRequest.BodyPublishers.ofString(body));
        } else if (method.equals("PATCH")) {
            requestBuilder.header("Content-Type", "application/json");
            requestBuilder.header("Prefer", "return=representation");
            requestBuilder.method(method, HttpRequest.BodyPublishers.ofString(body));
        } else if (method.equals("DELETE")) {
            requestBuilder.method("DELETE", HttpRequest.BodyPublishers.noBody());
        } else {
            requestBuilder.GET();
        }
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(requestBuilder.build(), HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
