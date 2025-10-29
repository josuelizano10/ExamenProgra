/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.una.lab612.githubclient.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String login;
    private String name;         // nombre
    private String bio;          // bio
    private String location;     // ubicación
    private String blog;         // blog/web

    @JsonProperty("avatar_url")
    private String avatarUrl;    // avatar

    private int followers;       // seguidores
    private int following;       // seguidos

    @JsonProperty("created_at")
    private String createdAt;    // fecha de creación

    // Getters
    public String getLogin() { return login; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getBlog() { return blog; }
    public String getAvatarUrl() { return avatarUrl; }
    public int getFollowers() { return followers; }
    public int getFollowing() { return following; }
    public String getCreatedAt() { return createdAt; }

    @Override public String toString() {
        return (name != null && !name.isBlank()) ? name : login;
    }
}