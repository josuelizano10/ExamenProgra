/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.una.lab612.githubclient.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.una.lab612.githubclient.domain.Repo;
import edu.una.lab612.githubclient.domain.User;
import util.RateLimitInfo;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;

public class GitHubApi {
    private static final String BASE = "https://api.github.com";

    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    // === NUEVO: guarda el último estado de rate limit leído de headers ===
    private volatile RateLimitInfo lastRateLimit;
    public RateLimitInfo lastRateLimit() { return lastRateLimit; }

    private void captureRateLimit(HttpResponse<?> res) {
        // Crea el RateLimitInfo a partir de los headers y guárdalo
        lastRateLimit = RateLimitInfo.from(res.headers());
    }

    private static void check(HttpResponse<?> res) {
        int s = res.statusCode();
        if (s == 200) return;
        if (s == 404) throw new RuntimeException("Usuario no encontrado (404).");
        if (s == 403) throw new RuntimeException("Límite de peticiones (403).");
        // Opcional: 429 (Too Many Requests) si algún proxy lo usa
        if (s == 429) throw new RuntimeException("Demasiadas peticiones (429).");
        throw new RuntimeException("Error HTTP: " + s);
    }

    public User getUser(String username) throws IOException, InterruptedException {
        var req = HttpClientFactory.request(BASE + "/users/" + username).GET().build();
        var res = HttpClientFactory.client().send(req, HttpResponse.BodyHandlers.ofString());
        captureRateLimit(res);   // <<< NUEVO
        check(res);
        return mapper.readValue(res.body(), User.class);
    }

    public List<Repo> getRepos(String username) throws IOException, InterruptedException {
        var req = HttpClientFactory.request(
                BASE + "/users/" + username + "/repos?per_page=100&sort=updated"
        ).GET().build();
        var res = HttpClientFactory.client().send(req, HttpResponse.BodyHandlers.ofString());
        captureRateLimit(res);   // <<< NUEVO
        check(res);
        Repo[] arr = mapper.readValue(res.body(), Repo[].class);
        return Arrays.asList(arr);
    }
}
