import java.util.ArrayList;
import java.util.List;

public class Club {
    private String nombre;
    private List<Cancha> canchas;

    public Club(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre de club obligatorio");
        }
        this.nombre = nombre;
        this.canchas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Cancha> getCanchas() {
        return canchas;
    }

    public void addCancha(Cancha cancha) {
        if (cancha == null) return;
        if (!canchas.contains(cancha)) {
            canchas.add(cancha);
        }
    }

    @Override
    public String toString() {
        return "Club{nombre='" + nombre + "', canchas=" + canchas + "}";
    }
}
