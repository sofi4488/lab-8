import java.io.IOException;
import java.time.LocalDate;

public class RegistroAsistencia {

    Empleado[] ingresos = new Empleado[0];
    Empleado[] salidas  = new Empleado[0];
    LocalDate fecha;
    IOAsistencia io = IOAsistencia.getInstance();

    public RegistroAsistencia(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void agregarIngreso(Empleado e) { ingresos = agregar(ingresos, e); }
    public void agregarSalida(Empleado e)  { salidas  = agregar(salidas,  e); }

    private Empleado[] agregar(Empleado[] arr, Empleado e) {
        Empleado[] temp = new Empleado[arr.length + 1];
        for (int i = 0; i < arr.length; i++) temp[i] = arr[i];
        temp[arr.length] = e;
        return temp;
    }

    public void guardarIngresos() throws IOException { io.writeIngresos(ingresos, fecha); }
    public void guardarSalidas()  throws IOException { io.writeSalidas(salidas,   fecha); }

    public void cargarIngresos() throws IOException, ClassNotFoundException { ingresos = io.readIngresos(fecha); }
    public void cargarSalidas()  throws IOException, ClassNotFoundException { salidas  = io.readSalidas(fecha);  }

    public void exportarTxt() throws IOException { io.exportarTxt(ingresos, salidas, fecha); }

    public void mostrarIngresos() {
        System.out.println("\n--- INGRESOS " + fecha + " ---");
        for (Empleado e : ingresos) System.out.println(e.registroIngreso());
    }

    public void mostrarSalidas() {
        System.out.println("\n--- SALIDAS " + fecha + " ---");
        for (Empleado e : salidas) System.out.println(e.registroSalida());
    }
}