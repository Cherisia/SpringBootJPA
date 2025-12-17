package com.cherisia.sb.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClients {

    private final String jwt;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String baseURL;

    public HttpClients(){
        this.jwt = "eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiIsIng1dCI6IktYMk40TkRDSTJ5NTA5NWpjTWk5TllqY2lyZyIsImtpZCI6IktYMk40TkRDSTJ5NTA5NWpjTWk5TllqY2lyZyJ9.eyJpc3MiOiJodHRwczovL2x1ZHkuZ2FtZS5vbnN0b3ZlLmNvbSIsImF1ZCI6Imh0dHBzOi8vbHVkeS5nYW1lLm9uc3RvdmUuY29tL3Jlc291cmNlcyIsImNsaWVudF9pZCI6IjEwMDAwMDAwMDA1ODgzMzMifQ.TlwMHlDp_KfgoKblvaqgsN2xPML4PQhmKLOWcnDHWeKmQplKZvsY6zuOTEp1A3key56nO6lU1TSC7R7_x1dXWaxriuCsT5obqXnz6jdTPjm4o_MDPta3F8q5E3k6wd9yTU-VGwCQiHVpCK9n7uLT6tk9JNmiETaHwtzUdjhAaP4t4ML7zIkbbxHfAZAKGzrsRoogpznGERRT56dYgTQDKwDXwMCZzU7AmU6p1-onlkqkJD4Pe1hESPzZNH_FU0DscTId3oD1_xCrbV6FWEr7RyifSrZQUU4Jwz38DSq2BtbXJUKNwpv8DJKFc4fszG9oTIhKCyKmdBoDCtN2KbKagg";
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.baseURL = "https://developer-lostark.game.onstove.com";
    }

    public <T> T getData(String endPoint, Class<T> responseClass) throws IOException, InterruptedException {
        String URL = this.baseURL + endPoint;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .GET()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + this.jwt)
                .build();
        HttpResponse<String> response = this.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return this.objectMapper.readValue(response.body(), responseClass);
        } else {
            throw new RuntimeException("HTTP error: " + response.statusCode() + " / body: " + response.body());
        }
    }

    public <T, R> R postData(String endPoint, T requestBody, Class<R> responseClass) throws IOException, InterruptedException {
        String URL = this.baseURL + endPoint;
        String jsonBody = objectMapper.writeValueAsString(requestBody);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + this.jwt)
                .build();

        HttpResponse<String> response = this.httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            // JSON 문자열을 Java 객체로 변환
            return objectMapper.readValue(response.body(), responseClass);
        } else {
            throw new RuntimeException("HTTP error: " + response.statusCode() + " / body: " + response.body());
        }
    }
}
