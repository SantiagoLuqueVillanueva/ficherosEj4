package poo;

import java.util.HashMap;
import java.io.*;

public class GestorInventario {
    private HashMap<Integer, Producto> inventario;

    public GestorInventario() {
        this.inventario = new HashMap<>();
    }

    public void agregarProducto(Producto nuevoProducto) {
        if (inventario.containsKey(nuevoProducto.getId())) {
            System.out.println("Error: Ya existe un producto con el ID " + nuevoProducto.getId());
        } else {
            inventario.put(nuevoProducto.getId(), nuevoProducto);
            System.out.println("Producto añadido correctamente: " + nuevoProducto.getNombre());
        }
    }

    public void verInventario() {
        if (inventario.isEmpty()) {
            System.out.println("El inventario está vacío en este momento.");
        } else {
            System.out.println("\n--- INVENTARIO ACTUAL ---");
            for (Producto p : inventario.values()) {
                System.out.println(p.toString());
            }
            System.out.println("-------------------------\n");
        }
    }

    public void buscarProducto(int idBuscado) {
        if (inventario.containsKey(idBuscado)) {
            Producto p = inventario.get(idBuscado);
            System.out.println("Producto encontrado: " + p.toString());
        } else {
            System.out.println("Aviso: No se ha encontrado ningún producto con el ID " + idBuscado);
        }
    }

    public void guardarInventario() {
        try (
                FileWriter fr = new FileWriter("inventario.txt");
                BufferedWriter bw = new BufferedWriter(fr);) {
            for (Producto p : inventario.values()) {
                String linea = p.getId() + ";" + p.getNombre() + ";" + p.getCantidad() + ";" + p.getPrecio();
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Inventario guardado correctamente en 'inventario.txt'.");
        } catch (IOException e) {
            System.out.println("Error al guardar el inventario: " + e.getMessage());
        }
    }

    public void cargarInventario() {
        File archivo = new File("inventario.txt");

        if (!archivo.exists()) {
            System.out.println("No se encontró un inventario previo. Se creará uno nuevo al guardar.");
            return;
        }

        try (
                FileReader fr = new FileReader("inventario.txt");
                BufferedReader br = new BufferedReader(fr);) {
            String linea;
            int productosCargados = 0;

            while ((linea = br.readLine()) != null) {
                try {
                    String[] partes = linea.split(";");

                    int id = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    int cantidad = Integer.parseInt(partes[2]);
                    double precio = Double.parseDouble(partes[3]);

                    Producto p = new Producto(id, nombre, cantidad, precio);

                    inventario.put(id, p);
                    productosCargados++;
                } catch (Exception e) {
                    System.out.println("Aviso: Se saltó una línea corrupta en el archivo -> " + linea);
                }
                System.out.println("Se han cargado " + productosCargados + " productos desde el archivo.");
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el inventario: " + e.getMessage());
        }
    }
}
