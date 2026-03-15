import java.util.ArrayList;

public class GestorTurnos {
    ArrayList<Turno> turnos = new ArrayList<>();

    boolean agregarTurno(Turno nuevoTurno) {

        boolean conflicto = false;

        for (Turno turno : turnos) {

            if (turno.persona.equalsIgnoreCase(nuevoTurno.persona) && nuevoTurno.solapaCon(turno)) {

                System.out.println("Turno inválido para " + nuevoTurno.persona + ": solapa con otro turno.");
                conflicto = true;
                break;
            }
        }

        if (!conflicto) {
            turnos.add(nuevoTurno);
            System.out.println("Turno añadido correctamente.");
            return true;
        }

        return false;
    }

    void mostrarTurnos() {
        if (turnos.isEmpty()) {
            System.out.println("No hay turnos registrados.");
            return;
        }

        for (Turno turno : turnos) {
            turno.mostrarTurno();
        }
    }

    void mostrarTurnosDe(String persona) {
        boolean encontrado = false;

        for (Turno turno : turnos) {
            if (turno.persona.equalsIgnoreCase(persona)) {
                turno.mostrarTurno();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron turnos para " + persona);
        }
    }

    boolean estaOcupado(String persona, int hora) {
        for (Turno turno : turnos) {
            if (turno.persona.equalsIgnoreCase(persona)
                    && hora >= turno.horaInicio
                    && hora < turno.horaFin) {
                return true;
            }
        }
        return false;
    }

    void eliminarTurno(Turno removerTurno) {
        for (int i = 0; i < turnos.size(); i++) {
            Turno turno = turnos.get(i);

            if (turno.persona.equalsIgnoreCase(removerTurno.persona)
                    && turno.horaInicio == removerTurno.horaInicio
                    && turno.horaFin == removerTurno.horaFin) {
                turnos.remove(i);
                System.out.println("Turno eliminado correctamente.");
                return;
            }
        }

        System.out.println("No se encontró el turno a eliminar.");
    }
}