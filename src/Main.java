import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static RegistroAsistencia registro = new RegistroAsistencia(LocalDate.now());
    static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar salida");
            System.out.println("3. Ver ingresos");
            System.out.println("4. Ver salidas");
            System.out.println("5. Guardar");
            System.out.println("6. Cargar");
            System.out.println("7. Exportar .txt");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            op = leerInt();

            switch (op) {
                case 1 -> registrar(true);
                case 2 -> registrar(false);
                case 3 -> registro.mostrarIngresos();
                case 4 -> registro.mostrarSalidas();
                case 5 -> {
                    try {
                        registro.guardarIngresos();
                        registro.guardarSalidas();
                        System.out.println("Guardado OK");
                    } catch (IOException e) {
                        System.out.println("Error al guardar: " + e.getMessage());
                    }
                }
                case 6 -> {
                    try {
                        registro.cargarIngresos();
                        registro.cargarSalidas();
                        System.out.println("Cargado OK");
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Error al cargar: " + e.getMessage());
                    }
                }
                case 7 -> {
                    try {
                        registro.exportarTxt();
                        System.out.println("Exportado OK");
                    } catch (IOException e) {
                        System.out.println("Error al exportar: " + e.getMessage());
                    }
                }
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion invalida.");
            }
        } while (op != 0);
    }

    static void registrar(boolean esIngreso) {
        System.out.print("RUT: ");
        String rut = sc.nextLine().trim();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Hora (HH:mm): ");
        try {
            LocalTime hora = LocalTime.parse(sc.nextLine().trim(), FMT);
            if (esIngreso) registro.agregarIngreso(new Empleado(rut, nombre, hora));
            else           registro.agregarSalida(new Empleado(rut, nombre, hora));
            System.out.println("Registrado OK");
        } catch (DateTimeParseException e) {
            System.out.println("Hora invalida. Use HH:mm");
        }
    }

    static int leerInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}