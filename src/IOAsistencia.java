import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class IOAsistencia {

    private static IOAsistencia instance = null;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd_MM_yyyy");

    private IOAsistencia() {}

    public static IOAsistencia getInstance() {
        if (instance == null) instance = new IOAsistencia();
        return instance;
    }

    // Escritura ─────────────────────────────────────────────────────────────

    public void writeIngresos(Empleado[] arr, LocalDate fecha) throws IOException {
        escribirObj("Ingreso_" + fecha.format(FMT) + ".obj", arr);
    }

    public void writeSalidas(Empleado[] arr, LocalDate fecha) throws IOException {
        escribirObj("Salida_" + fecha.format(FMT) + ".obj", arr);
    }

    private void escribirObj(String archivo, Empleado[] arr) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo));
        for (Empleado e : arr) oos.writeObject(e);
        oos.close();
    }

    // Lectura ───────────────────────────────────────────────────────────────

    public Empleado[] readIngresos(LocalDate fecha) throws IOException, ClassNotFoundException {
        return leerObj("Ingreso_" + fecha.format(FMT) + ".obj");
    }

    public Empleado[] readSalidas(LocalDate fecha) throws IOException, ClassNotFoundException {
        return leerObj("Salida_" + fecha.format(FMT) + ".obj");
    }

    private Empleado[] leerObj(String archivo) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo));
        Empleado[] arr = new Empleado[0];
        while (true) {
            try {
                Empleado e = (Empleado) ois.readObject();
                Empleado[] temp = new Empleado[arr.length + 1];
                for (int i = 0; i < arr.length; i++) temp[i] = arr[i];
                temp[arr.length] = e;
                arr = temp;
            } catch (EOFException ex) { break; }
        }
        ois.close();
        return arr;
    }

    // Exportar .txt ─────────────────────────────────────────────────────────

    public void exportarTxt(Empleado[] ingresos, Empleado[] salidas, LocalDate fecha) throws IOException {
        escribirTxt("Ingreso_" + fecha.format(FMT) + ".txt", ingresos, true);
        escribirTxt("Salida_"  + fecha.format(FMT) + ".txt", salidas,  false);
    }

    private void escribirTxt(String archivo, Empleado[] arr, boolean esIngreso) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
        for (Empleado e : arr) {
            bw.write(esIngreso ? e.registroIngreso() : e.registroSalida());
            bw.newLine();
        }
        bw.close();
    }
}