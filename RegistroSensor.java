
import java.time.LocalDateTime;

public class RegistroSensor {

    // Tipos de datos primitivos
    private int id;
    private double temperatura;
    private double humedad;
    private boolean activo;
    private char calidad;

    // Tipos de datos objeto
    private String ubicacion;
    private LocalDateTime fechaHora;

    // Constructor
    public RegistroSensor(int id, double temperatura,
                          double humedad, boolean activo,
                          char calidad, String ubicacion,
                          LocalDateTime fechaHora) {

        this.id = id;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.activo = activo;
        this.calidad = calidad;
        this.ubicacion = ubicacion;
        this.fechaHora = fechaHora;
    }

    // Métodos getters
    public int getId() {
        return id;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getHumedad() {
        return humedad;
    }

    public boolean isActivo() {
        return activo;
    }

    public char getCalidad() {
        return calidad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    // Mostrar información
    public void mostrarRegistro() {
        System.out.println("ID: " + id);
        System.out.println("Temperatura: " + temperatura);
        System.out.println("Humedad: " + humedad);
        System.out.println("Activo: " + activo);
        System.out.println("Calidad: " + calidad);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Fecha: " + fechaHora);
    }
}
