/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.net.http.HttpHeaders;
import java.time.*;
import java.util.Optional;

/** Info de rate limit (GitHub REST) tomada de los headers HTTP. */
public record RateLimitInfo(int limit, int remaining, long resetEpochSeconds) {

    /** Construye desde los headers del HttpClient (java.net.http). */
    public static RateLimitInfo from(HttpHeaders headers) {
        int limit = firstAsInt(headers, "X-RateLimit-Limit", -1);
        int remaining = firstAsInt(headers, "X-RateLimit-Remaining", -1);
        long reset = firstAsLong(headers, "X-RateLimit-Reset", -1L);
        return new RateLimitInfo(limit, remaining, reset);
    }

    private static int firstAsInt(HttpHeaders h, String name, int def) {
        return h.firstValue(name).map(Integer::parseInt).orElse(def);
    }

    private static long firstAsLong(HttpHeaders h, String name, long def) {
        return h.firstValue(name).map(Long::parseLong).orElse(def);
    }

    /** Instante local cuando se reinicia la cuota, o null si no disponible. */
    public ZonedDateTime resetAtLocal() {
        if (resetEpochSeconds <= 0) return null;
        return Instant.ofEpochSecond(resetEpochSeconds).atZone(ZoneId.systemDefault());
    }

    /** Segundos restantes para el reset; -1 si no disponible. */
    public long secondsUntilReset() {
        if (resetEpochSeconds <= 0) return -1;
        return resetEpochSeconds - Instant.now().getEpochSecond();
    }

    /** True si estás cerca del límite (por ejemplo, <= 3 restantes). */
    public boolean isLow() {
        return remaining >= 0 && remaining <= 3;
    }

    /** Resumen legible: "limit: 60, remaining: 2, reset: 2025-10-29 00:45" */
    public String summary() {
        String when = Formatter.format(resetAtLocal());
        return "limit: " + limit + ", remaining: " + remaining + ", reset: " + when;
    }
}