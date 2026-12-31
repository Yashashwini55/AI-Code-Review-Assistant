
package com.codereview.aicodereview.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(30))
            .build();

    public String reviewCode(String sourceCode) {

        try {

            // 1. Prepare AI prompt
            String prompt = """
                    You are an expert Java code reviewer.

                    Review the following Java code carefully.

                    Identify:

                    1. Bugs and errors
                    2. Code quality issues
                    3. Security vulnerabilities
                    4. Performance improvements
                    5. Code smells
                    6. Java best practices
                    7. Suggested corrected code

                    Explain every issue in simple language.

                    Also provide:
                    - Overall code quality
                    - Positive aspects
                    - Improvement suggestions

                    Java Code:
                    """ + sourceCode;

            // 2. Prepare Gemini request body
            Map<String, Object> requestBody = Map.of(
                    "contents", List.of(
                            Map.of(
                                    "parts", List.of(
                                            Map.of("text", prompt)
                                    )
                            )
                    )
            );

            String jsonBody =
                    objectMapper.writeValueAsString(requestBody);

            // 3. Create HTTP request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .timeout(Duration.ofSeconds(90))
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            // 4. Send request with retry support
            HttpResponse<String> response = null;

            for (int attempt = 1; attempt <= 3; attempt++) {

                System.out.println(
                        "Gemini API attempt: " + attempt
                );

                response = httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

                // Successful response
                if (response.statusCode() >= 200 &&
                        response.statusCode() < 300) {

                    break;
                }

                // Retry temporary server or quota errors
                if ((response.statusCode() == 503 ||
                        response.statusCode() == 429) &&
                        attempt < 3) {

                    System.out.println(
                            "Gemini temporarily unavailable. Retrying..."
                    );

                    Thread.sleep(3000);

                    continue;
                }

                // Other errors
                throw new RuntimeException(
                        "Gemini API error: " + response.body()
                );
            }

            // 5. Check response
            if (response == null ||
                    response.statusCode() < 200 ||
                    response.statusCode() >= 300) {

                throw new RuntimeException(
                        "Gemini failed after multiple attempts."
                );
            }

            // 6. Extract AI-generated review
            JsonNode root =
                    objectMapper.readTree(response.body());

            JsonNode result = root.path("candidates")
                    .path(0)
                    .path("content")
                    .path("parts")
                    .path(0)
                    .path("text");

            if (result.isMissingNode() || result.isNull()) {

                throw new RuntimeException(
                        "Gemini returned an empty review."
                );
            }

            // 7. Return AI feedback
            return result.asText();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Gemini request was interrupted.",
                    e
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to generate AI code review: "
                            + e.getMessage(),
                    e
            );
        }
    }
}
