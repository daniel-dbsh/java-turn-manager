public class Turno {
    String persona;
    int horaInicio;
    int horaFin;

    public Turno(String persona, int horaInicio, int horaFin) {
        this.persona = persona;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    void mostrarTurno() {
        System.out.println(persona + " " + horaInicio + ":00 - " + horaFin + ":00");
    }

    boolean solapaCon(Turno turno) {
        return !(horaFin <= turno.horaInicio || turno.horaFin <= horaInicio);
    }
}