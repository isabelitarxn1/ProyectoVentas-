
import util.GeneradorArchivos;
import java.io.IOException;

public class GenerateInfoFiles {
    public static void main(String[] args) {
        try {
            GeneradorArchivos.crearArchivoProductos(5, "data/productos.txt");
            GeneradorArchivos.crearArchivoVendedores(3, "data/vendedores.txt");
            System.out.println("✅ Archivos generados exitosamente.");
        } catch (IOException e) {
            System.err.println("❌ Error al generar los archivos: " + e.getMessage());
        }
    }
}
