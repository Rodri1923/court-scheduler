public class Cancha {
    private String nombre;
    private String tipo;
    private Club club;

    public Cancha(String nombre, String tipo, Club club) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre de cancha obligatorio");
        }
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Tipo de cancha obligatorio");
        }
        if (club == null) {
            throw new IllegalArgumentException("La cancha debe pertenecer a un club existente");
        }
        this.nombre = nombre;
        this.tipo = tipo;
        this.club = club;
        club.addCancha(this);
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public Club getClub() {
        return club;
    }

    @Override
    public String toString() {
        return "Cancha{nombre='" + nombre + "', tipo='" + tipo + "', club='" + club.getNombre() + "'}";
    }
}
