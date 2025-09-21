import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        SistemaReservas sistema = new SistemaReservas();

        // Crear usuarios
        Usuario u1 = new Usuario("Rodrigo", "rodrigo@email.com");
        sistema.agregarUsuario(u1);

        // Crear club y canchas
        Club club1 = new Club("Club Colonia Rowing");
        sistema.agregarClub(club1);

        Cancha c1 = new Cancha("Gallinero", "Fut 5", club1);
        Cancha c2 = new Cancha("Cancha de Basket", "Basketball", club1);

        // Registrar reservas con manejo de excepciones
        try {
            // Reserva en c1
            Reserva r1 = new Reserva(u1, c1, LocalDateTime.now(), LocalDateTime.now().plusHours(1));
            sistema.reservar(r1);

            // Intento de reserva solapada en c1 (debería fallar)
            Reserva r2 = new Reserva(u1, c1, LocalDateTime.now().plusMinutes(30), LocalDateTime.now().plusHours(1).plusMinutes(30));
            sistema.reservar(r2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al reservar: " + e.getMessage());
        }

        try {
            // Reserva en c2 (no solapa, debería funcionar)
            Reserva r3 = new Reserva(u1, c2, LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(3));
            sistema.reservar(r3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al reservar: " + e.getMessage());
        }

        // Listar todas las reservas
        sistema.listarReservas();
    }
}
