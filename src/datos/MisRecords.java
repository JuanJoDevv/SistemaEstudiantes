package datos;

public class MisRecords {

    // --- TAREA: 3 EJEMPLOS DE RECORDS ---

    // 1. Coordenadas GPS (Datos inmutables)
    public record CoordenadaGPS(double latitud, double longitud) {}

    // 2. Usuario (Para login)
    public record UsuarioDTO(String usuario, String email) {}

    // 3. Producto (Clave compuesta)
    public record ProductoKey(String codigo, int lote) {}

    // MAIN PARA PROBARLOS (Dale Play aquí si el profe pide verlos)
    public static void main(String[] args) {
        System.out.println("✅ Probando Records...");

        CoordenadaGPS casa = new CoordenadaGPS(4.53, -75.67);
        System.out.println("GPS: " + casa.latitud() + ", " + casa.longitud());

        UsuarioDTO user = new UsuarioDTO("JuanJo", "juan@email.com");
        System.out.println("User: " + user); // Se imprime bonito solo
    }
}