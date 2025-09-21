import java.util.ArrayList;

public class SistemaReservas {
    private ArrayList<Usuario> usuarios;
    private ArrayList<Club> clubes;
    private ArrayList<Reserva> reservas;

    public SistemaReservas() {
        usuarios = new ArrayList<>();
        clubes = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    // Agregar usuario
    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

    // Agregar club
    public void agregarClub(Club c) {
        clubes.add(c);
    }

    // Agregar cancha a club existente
    public void agregarCanchaAClub(Cancha cancha, Club club) {
        if (!clubes.contains(club)) {
            throw new IllegalArgumentException("El club no existe en el sistema");
        }
        club.addCancha(cancha);
    }

    // Registrar reserva con validación de solapamiento
    public void reservar(Reserva r) {
        for (Reserva existente : reservas) {
            // Solo revisamos reservas de la misma cancha
            if (existente.getCancha().equals(r.getCancha())) {
                // Horarios de la reserva existente y la nueva
                var inicioExistente = existente.getInicio();
                var finExistente = existente.getFin();
                var inicioNuevo = r.getInicio();
                var finNuevo = r.getFin();

                // Validación de solapamiento
                if (inicioNuevo.isBefore(finExistente) && finNuevo.isAfter(inicioExistente)) {
                    throw new IllegalArgumentException(
                        String.format(
                            "La reserva del usuario '%s' en la cancha '%s' (%s - %s) se solapa con otra reserva existente (%s - %s)",
                            r.getUsuario().getNombre(),
                            r.getCancha().getNombre(),
                            r.getInicio(),
                            r.getFin(),
                            inicioExistente,
                            finExistente
                        )
                    );
                }
            }
        }
        reservas.add(r);
    }

    // Listar todas las reservas
    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas.");
        } else {
            for (Reserva r : reservas) {
                System.out.println(r);
            }
        }
    }

    // Obtener lista de clubes
    public ArrayList<Club> getClubes() {
        return clubes;
    }

    // Obtener lista de usuarios
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
}
