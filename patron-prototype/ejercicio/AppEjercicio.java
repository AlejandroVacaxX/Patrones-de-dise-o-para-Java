package ejercicio;
public class AppEjercicio {
    public static void main(String[] args) {
        Contenido contenido1 = new Contenido("Informe anual con resultados positivos.");
        Metadatos metadatos1 = new Metadatos("Ana Pérez", "2025-07-08");
        Formato formato1 = new Formato("PDF", "1.0");
        Documento doc1 = new Documento("Informe Anual", contenido1, metadatos1, formato1);

        // COPIA DEL SEGUNDO DOCUMENTO
        // EJERCICIO: MODFICAR PARA USAR EL PATRÓN DE DISEÑO PROTOTIPO
        Contenido contenido2 = new Contenido("Informe anual con resultados positivos y recomendaciones.");
        Metadatos metadatos2 = new Metadatos("Ana Pérez", "2025-07-08");
        Formato formato2 = new Formato("PDF", "1.0");
        Documento doc2 = new Documento("Informe Anual - Versión Extendida", contenido2, metadatos2, formato2);

        doc1.mostrarInfo();
        doc2.mostrarInfo();
    }
}