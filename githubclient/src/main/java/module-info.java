module edu.una.lab612.githubclient {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;

    // HTTP + JSON
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;

    // --- Paquetes que usan FXML (deben estar "open" para reflexión) ---
    // Tienes controladores en el paquete base y también en 'ui'
    opens edu.una.lab612.githubclient to javafx.fxml;
    opens ui to javafx.fxml;

    // --- POJOs para Jackson (open para reflexión) ---
    opens edu.una.lab612.githubclient.domain to com.fasterxml.jackson.databind;

    // --- Exporta los paquetes que usarás desde fuera del módulo (y en general buena práctica) ---
    exports edu.una.lab612.githubclient;           // App, Primary/SecondaryController (si los usas)
    exports edu.una.lab612.githubclient.domain;    // User, Repo, etc.
    exports edu.una.lab612.githubclient.service;   // GitHubApi, HttpClientFactory
    exports ui;                                     // MainApp, MainController (están en 'ui')
    exports util;                                   // Formatter, RateLimitInfo (si los usas)
}