package com.alura.literalura.client;


import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Component
public class GutendexClient {

    private final HttpClient client = HttpClient.newHttpClient();

    public String buscarLibros(String query) {
        try {
            // Codificar el título para que los espacios y caracteres especiales sean válidos en la URL
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://gutendex.com/books/?search=" + encodedQuery))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return response.body();
            } else {
                throw new RuntimeException("Error: " + response.statusCode());
            }
        } catch (Exception e) {
            throw new RuntimeException("Error en la solicitud: " + e.getMessage(), e);
        }
    }
}