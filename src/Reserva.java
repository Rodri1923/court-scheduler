import java.time.LocalDateTime;

public class Reserva {
    private Usuario usuario;
    private Cancha cancha;
    private LocalDateTime inicio;
    private LocalDateTime fin;

    public Reserva(Usuario usuario, Cancha cancha, LocalDateTime inicio, LocalDateTime fin) {
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Fechas de reserva no pueden ser null");
        }
        if (!inicio.isBefore(fin)) {
            throw new IllegalArgumentException("Fecha de inicio debe ser anterior a fecha de fin");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario obligatorio");
        }
        if (cancha == null) {
            throw new IllegalArgumentException("Cancha obligatoria");
        }

        this.usuario = usuario;
        this.cancha = cancha;
        this.inicio = inicio;
        this.fin = fin;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    @Override
    public String toString() {
        return "Reserva{usuario=" + usuario + ", cancha=" + cancha + ", inicio=" + inicio + ", fin=" + fin + "}";
    }
}
