GitHub Client – JavaFX

Aplicación de escritorio hecha con JavaFX 21 + Maven que permite buscar un usuario de GitHub, mostrar su perfil, listar repos públicos y visualizar un resumen de lenguajes (conteo y porcentaje). También muestra el Rate Limit de GitHub.

Funcionalidad
Búsqueda por username (ej. octocat).
Perfil: nombre/bio, seguidores y seguidos.
Repos públicos:
nombre y lenguaje principal,
estrellas, forks,
fechas de creación y última actualización (zona horaria local).
Lenguajes:
gráfico de torta (conteo por lenguaje),
lista con porcentajes ordenados de mayor a menor.
Rate Limit: muestra limit, remaining y reset en la barra de estado.

Requisitos
JDK 17+ (recomendado 17 o 21).
Maven 3.8+.
Internet abierto a https://api.github.com.
JavaFX se maneja vía dependencias Maven (no necesitas instalarlo aparte).

Uso de la interfaz
Inicia la app.
En la barra superior escribe el username (ej.: octocat) y presiona Buscar.
Revisa:
Perfil (panel izquierdo arriba).
Repos públicos (panel izquierdo abajo).
Cada ítem incluye: [lenguaje] ⭐ ⑂ • creado • actualizado.
Lenguajes (panel derecho):
Torta con conteo.
Lista con porcentaje y total por lenguaje.

<img width="1202" height="785" alt="image" src="https://github.com/user-attachments/assets/1a2f5324-560c-4ac6-81d5-9bca87e3bf18" />

Solución de problemas
404 Not Found al buscar
Username mal escrito o con espacios. Intenta octocat.
Si pegaste un nombre con @ o caracteres especiales, corrígelo.
403 Forbidden / límite de peticiones
Has agotado la cuota anónima. Espera al reset (lo muestra la barra de estado).
(Mejora futura: soportar token personal para elevar la cuota.)
No abre el FXML / Scene Builder
Asegúrate de que primary.fxml esté en src/main/resources/edu/una/lab612/githubclient/.
El fx:controller debe ser edu.una.lab612.githubclient.PrimaryController.
Usa JavaFX 21 (el pom.xml lo define con ${javafx.version}).
Lenguajes no aparecen / gráfico vacío
El usuario puede tener repos sin lenguaje definido o no tener repos públicos.
Verifica conexión a Internet.







