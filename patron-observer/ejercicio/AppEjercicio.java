package ejercicio;
public class AppEjercicio {
    public static void main(String[] args) {
        ReporteTrafico reporteTrafico = new ReporteTrafico();

        String mensaje = "Accidente en la autopista, se requiere asistencia inmediata.";
        Policia policia = new Policia("Alejandro Vaca");
        Conductor conductor = new Conductor("Isaac Muciño");
        reporteTrafico.agregar(policia);
        reporteTrafico.agregar(conductor);
        // Generar reporte de tráfico
        reporteTrafico.notificar(mensaje);
    }
}