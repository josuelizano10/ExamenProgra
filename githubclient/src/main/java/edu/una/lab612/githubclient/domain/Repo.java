/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.una.lab612.githubclient.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Repo {
    private String name;            // nombre
    private String description;     // descripción
    private String language;        // lenguaje principal

    @JsonProperty("stargazers_count")
    private int stars;              // estrellas

    @JsonProperty("forks_count")
    private int forks;              // forks

    @JsonProperty("created_at")
    private String createdAt;       // fecha de creación (ISO-8601)

    @JsonProperty("updated_at")
    private String updatedAt;       // última actualización (ISO-8601)

    // --- Getters ---
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLanguage() { return language; }
    public int getStars() { return stars; }
    public int getForks() { return forks; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }

    @Override public String toString() { return name; }
}