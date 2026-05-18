import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorPuntuacionTest {

    @Test
    public void debeSumarPuntosAlJugador() {

        GestorPuntuacion gestor = new GestorPuntuacion();

        gestor.sumarPuntos("Juan", 10);

        assertEquals(10, gestor.obtenerPuntos("Juan"));
    }


    @Test
    public void debeRestarPuntosAlJugador() {

        GestorPuntuacion gestor = new GestorPuntuacion();

        gestor.sumarPuntos("Juan", 20);

        gestor.restarPuntos("Juan", 5);

        assertEquals(15, gestor.obtenerPuntos("Juan"));
    }


    @Test
    public void debeObtenerPuntuacionActualDelJugador() {

        GestorPuntuacion gestor = new GestorPuntuacion();

        gestor.sumarPuntos("Ana", 50);

        assertEquals(50, gestor.obtenerPuntos("Ana"));
    }


    @Test
    public void debeReiniciarPuntosDelJugador() {

        GestorPuntuacion gestor = new GestorPuntuacion();

        gestor.sumarPuntos("Carlos", 100);

        gestor.reiniciarPuntos("Carlos");

        assertEquals(0, gestor.obtenerPuntos("Carlos"));
    }
}