import java.util.HashMap;
import java.util.Map;

public class GestorPuntuacion {

    private Map<String, Integer> puntuaciones = new HashMap<>();

    public void sumarPuntos(String jugador, int puntos) {
        puntuaciones.put(jugador, puntos);
    }

    public int obtenerPuntos(String jugador) {
        return puntuaciones.getOrDefault(jugador, 0);
    }



    public void restarPuntos(String jugador, int puntos) {

    int puntosActuales = obtenerPuntos(jugador);

    puntuaciones.put(jugador, puntosActuales - puntos);
    }

    public void reiniciarPuntos(String jugador) {
    puntuaciones.put(jugador, 0);
    }
}