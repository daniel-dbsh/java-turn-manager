import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GestorTurnos gestor = new GestorTurnos();
        TurnoDAO turnoDAO = new TurnoDAO();

        int opcion;

        do {

            System.out.println("\n=== GESTOR DE TURNOS ===");
            System.out.println("1. Añadir turno");
            System.out.println("2. Mostrar todos los turnos");
            System.out.println("3. Mostrar turnos de una persona");
            System.out.println("4. Consultar si una persona está ocupada");
            System.out.println("5. Eliminar turno");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Introduce un número válido: ");
                scanner.next();
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre de la persona: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Hora de inicio: ");
                    int inicio = leerHora(scanner);

                    System.out.print("Hora de fin: ");
                    int fin = leerHora(scanner);

                    if (inicio >= fin) {
                        System.out.println("Error: la hora de inicio debe ser menor que la hora de fin.");
                        break;
                    }

                    Turno nuevoTurno = new Turno(nombre, inicio, fin);

                    if (gestor.agregarTurno(nuevoTurno)) {
                        turnoDAO.insertarTurno(nuevoTurno);
                    }

                    break;

                case 2:

                    gestor.mostrarTurnos();
                    break;

                case 3:

                    System.out.print("Nombre de la persona: ");
                    String personaBuscar = scanner.nextLine();
                    gestor.mostrarTurnosDe(personaBuscar);
                    break;

                case 4:

                    System.out.print("Nombre de la persona: ");
                    String personaOcupada = scanner.nextLine();

                    System.out.print("Hora a consultar: ");
                    int horaConsulta = leerHora(scanner);

                    if (gestor.estaOcupado(personaOcupada, horaConsulta)) {
                        System.out.println(personaOcupada + " está ocupado/a a las " + horaConsulta + ":00");
                    } else {
                        System.out.println(personaOcupada + " no está ocupado/a a las " + horaConsulta + ":00");
                    }

                    break;

                case 5:

                    System.out.print("Nombre de la persona: ");
                    String personaEliminar = scanner.nextLine();

                    System.out.print("Hora inicio: ");
                    int inicioEliminar = leerHora(scanner);

                    System.out.print("Hora fin: ");
                    int finEliminar = leerHora(scanner);

                    Turno turnoAEliminar = new Turno(personaEliminar, inicioEliminar, finEliminar);
                    gestor.eliminarTurno(turnoAEliminar);
                    turnoDAO.eliminarTurno(turnoAEliminar);

                    break;

                case 0:

                    System.out.println("Saliendo del programa...");
                    break;

                default:

                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    static int leerHora(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.print("Introduce una hora válida: ");
            scanner.next();
        }

        int hora = scanner.nextInt();
        scanner.nextLine();

        while (hora < 0 || hora > 23) {

            System.out.print("La hora debe estar entre 0 y 23. Inténtalo de nuevo: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Introduce una hora válida: ");
                scanner.next();
            }

            hora = scanner.nextInt();
            scanner.nextLine();
        }

        return hora;
    }
}