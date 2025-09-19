
package util;

import java.io.*;
import java.util.*;

public class GeneradorArchivos {
    private static final String[] NOMBRES = {"Ana", "Luis", "Pedro", "María", "Carlos"};
    private static final String[] APELLIDOS = {"Gómez", "Rodríguez", "Martínez", "López", "Pérez"};
    private static final String[] PRODUCTOS = {"Camisa", "Pantalón", "Zapatos", "Chaqueta", "Bolso"};

    public static void crearArchivoVendedores(int cantidad, String ruta) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            Random rand = new Random();
            for (int i = 0; i < cantidad; i++) {
                String tipoDoc = "CC";
                long docNum = 10000000 + rand.nextInt(90000000);
                String nombre = NOMBRES[rand.nextInt(NOMBRES.length)];
                String apellido = APELLIDOS[rand.nextInt(APELLIDOS.length)];
                writer.write(tipoDoc + ";" + docNum + ";" + nombre + ";" + apellido);
                writer.newLine();
                crearArchivoVentas(docNum, 3, ruta.replace("vendedores.txt", ""));
            }
        }
    }

    public static void crearArchivoProductos(int cantidad, String ruta) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            Random rand = new Random();
            for (int i = 1; i <= cantidad; i++) {
                String id = "P" + i;
                String nombre = PRODUCTOS[rand.nextInt(PRODUCTOS.length)];
                double precio = 10 + rand.nextDouble() * 90;
                writer.write(id + ";" + nombre + ";" + String.format("%.2f", precio));
                writer.newLine();
            }
        }
    }

    public static void crearArchivoVentas(long docNum, int cantidadProductos, String carpeta) throws IOException {
        Random rand = new Random();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(carpeta + "ventas_" + docNum + ".txt"))) {
            writer.write("CC;" + docNum);
            writer.newLine();
            for (int i = 1; i <= cantidadProductos; i++) {
                int cantidadVendida = 1 + rand.nextInt(10);
                writer.write("P" + i + ";" + cantidadVendida + ";");
                writer.newLine();
            }
        }
    }
}
