package edu.una.lab612.githubclient;

import edu.una.lab612.githubclient.domain.LanguageStats;
import edu.una.lab612.githubclient.domain.Repo;
import edu.una.lab612.githubclient.domain.User;
import edu.una.lab612.githubclient.service.GitHubApi;
import util.Formatter;
import util.RateLimitInfo; // <-- añadido para usar el resumen del rate limit

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class PrimaryController {

    // --- FXML: deben coincidir con tus fx:id en primary.fxml ---
    @FXML private TextField txtUser;
    @FXML private Button btnBuscar;
    @FXML private Label lblEstado;
    @FXML private Label lblNombre;
    @FXML private Label lblBio;
    @FXML private Label lblSeg;
    @FXML private ListView<String> lstRepos;     // IMPORTANTE: ListView<String>
    @FXML private PieChart chartLenguajes;
    @FXML private ListView<String> lstLangs;     // NUEVO: porcentajes por lenguaje

    // --- Servicio GitHub ---
    private final GitHubApi api = new GitHubApi();

    @FXML
    private void initialize() {
        if (btnBuscar != null) {
            btnBuscar.setOnAction(e -> buscar());
        }
        limpiarUI();
    }

    @FXML
    private void buscar() {
        final String username = txtUser.getText() == null ? "" : txtUser.getText().trim();
        if (username.isEmpty()) {
            setEstado("Ingrese un usuario de GitHub.");
            return;
        }

        btnBuscar.setDisable(true);
        setEstado("Buscando…");
        limpiarUI();

        CompletableFuture
            .supplyAsync(() -> {
                try {
                    User user  = api.getUser(username);
                    List<Repo> repos = api.getRepos(username);
                    return new Object[]{ user, repos };
                } catch (Exception ex) {
                    throw new RuntimeException(ex.getMessage(), ex);
                }
            })
            .whenComplete((result, err) -> Platform.runLater(() -> {
                btnBuscar.setDisable(false);

                if (err != null) {
                    setEstado("Error: " + err.getCause().getMessage());
                    return;
                }

                // Desempaquetar respuesta
                User user = (User) result[0];
                @SuppressWarnings("unchecked")
                List<Repo> repos = (List<Repo>) result[1];

                // Perfil
                String nombre = (user.getName() != null && !user.getName().isBlank())
                        ? user.getName() : user.getLogin();
                lblNombre.setText(nombre);
                lblBio.setText(Formatter.orDash(user.getBio()));
                lblSeg.setText("Seguidores: " + Formatter.humanCount(user.getFollowers())
                        + "  |  Siguiendo: " + Formatter.humanCount(user.getFollowing()));

                // Repos (lista) con fechas formateadas
                List<String> items = repos.stream()
                    .map(r -> r.getName()
                            + "  [" + (r.getLanguage() == null ? "—" : r.getLanguage()) + "]"
                            + "  ⭐" + r.getStars()
                            + "  ⑂" + r.getForks()
                            + "  • creado: " + Formatter.isoToLocalDateTime(r.getCreatedAt())
                            + "  • actualizado: " + Formatter.isoToLocalDateTime(r.getUpdatedAt())
                    )
                    .collect(Collectors.toList());
                lstRepos.getItems().setAll(items);

                // Conteo por lenguaje → gráfico + porcentajes en lista
                var stats = new LanguageStats();
                repos.forEach(r -> stats.add(r.getLanguage()));

                // Pie
                chartLenguajes.getData().clear();
                stats.asMap().forEach((lang, cnt) ->
                        chartLenguajes.getData().add(new PieChart.Data(lang, cnt)));

                // Porcentajes (orden descendente)
                int total = stats.asMap().values().stream().mapToInt(Integer::intValue).sum();
                var porcentajes = stats.asMap().entrySet().stream()
                        .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                        .map(e -> {
                            double p = total == 0 ? 0.0 : (100.0 * e.getValue() / total);
                            String pStr = String.format(Locale.US, "%.1f%%", p);
                            return e.getKey() + " — " + pStr + " (" + e.getValue() + ")";
                        })
                        .collect(Collectors.toList());
                lstLangs.getItems().setAll(porcentajes);

                // === NUEVO: mostrar Rate Limit en el estado ===
                RateLimitInfo rl = api.lastRateLimit();
                if (rl != null) {
                    String estado = "OK (" + repos.size() + " repos) — " + rl.summary();
                    if (rl.isLow()) estado += "  ⚠ casi sin cuota";
                    setEstado(estado);
                } else {
                    setEstado("OK (" + repos.size() + " repos)");
                }
            }));
    }

    private void limpiarUI() {
        lblNombre.setText("—");
        lblBio.setText("");
        lblSeg.setText("");
        lstRepos.getItems().clear();
        chartLenguajes.getData().clear();
        if (lstLangs != null) lstLangs.getItems().clear();
    }

    private void setEstado(String s) {
        lblEstado.setText(s == null ? "" : s);
    }
}
