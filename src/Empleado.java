import java.io.Serializable;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");

    String rut, nombre;
    LocalTime hora;

    public Empleado(String rut, String nombre, LocalTime hora) {
        this.rut    = rut;
        this.nombre = nombre;
        this.hora   = hora;
    }

    public String registroIngreso() {
        String s = "Rut: " + rut + " | Nombre: " + nombre + " | Hora de ingreso: " + hora.format(FMT);
        if (hora.isAfter(LocalTime.of(8, 30))) s += " [ATRASO]";
        return s;
    }

    public String registroSalida() {
        String s = "Rut: " + rut + " | Nombre: " + nombre + " | Hora de salida: " + hora.format(FMT);
        if (hora.isAfter(LocalTime.of(17, 0))) {
            long min = Duration.between(LocalTime.of(17, 0), hora).toMinutes();
            s += " [TIEMPO EXTRA: " + min / 60 + "h " + min % 60 + "m]";
        }
        return s;
    }


}
