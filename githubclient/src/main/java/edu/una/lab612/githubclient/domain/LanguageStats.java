/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.una.lab612.githubclient.domain;

import java.util.*;

public class LanguageStats {
    // lenguaje -> cantidad de repos que lo usan como principal
    private final Map<String, Integer> count = new HashMap<>();

    public void add(String language) {
        if (language == null || language.isBlank()) return;
        count.merge(language, 1, Integer::sum);
    }

    public Map<String, Integer> asMap() { return Collections.unmodifiableMap(count); }
}