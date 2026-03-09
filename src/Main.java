import java.util.Scanner;
import poo.*;

public class Main {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        GestorInventario miGestor = new GestorInventario();

        System.out.println("=== BIENVENIDO AL SISTEMA DE INVENTARIO ===");
        
        // 1. Cargamos los datos previos ANTES de mostrar el menú
        miGestor.cargarInventario(); 

        int opcion = 0;

        // Bucle do-while para mantener el menú repitiéndose
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Añadir un producto");
            System.out.println("2. Ver el inventario");
            System.out.println("3. Buscar un producto por ID");
            System.out.println("4. Guardar inventario en el fichero");
            System.out.println("5. Salir del programa");
            System.out.print("Elige una opción: ");
            
            // Leemos la opción elegida
            opcion = teclado.nextInt();
            teclado.nextLine(); // ¡OJO! Limpiamos el salto de línea que deja nextInt()

            switch (opcion) {
                case 1:
                    // Pedimos los datos para el nuevo producto [cite: 192]
                    System.out.print("Introduce el ID del producto: ");
                    int id = teclado.nextInt();
                    teclado.nextLine(); // Limpiamos

                    System.out.print("Introduce el nombre del producto: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Introduce la cantidad en stock: ");
                    int cantidad = teclado.nextInt();

                    System.out.print("Introduce el precio (usa coma para decimales): ");
                    double precio = teclado.nextDouble();
                    teclado.nextLine(); // Limpiamos

                    // Fabricamos el producto y se lo pasamos al gestor
                    Producto nuevo = new Producto(id, nombre, cantidad, precio);
                    miGestor.agregarProducto(nuevo);
                    break;

                case 2:
                    // Ver todos los productos [cite: 193]
                    miGestor.verInventario();
                    break;

                case 3:
                    // Buscar por ID [cite: 194]
                    System.out.print("Introduce el ID que deseas buscar: ");
                    int idBuscar = teclado.nextInt();
                    teclado.nextLine(); // Limpiamos
                    
                    miGestor.buscarProducto(idBuscar);
                    break;

                case 4:
                    // Guardado manual [cite: 195]
                    miGestor.guardarInventario();
                    break;

                case 5:
                    // Salir y guardar automáticamente (buenas prácticas)
                    System.out.println("Guardando datos antes de salir...");
                    miGestor.guardarInventario();
                    System.out.println("¡Gracias por usar el sistema! Hasta pronto.");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, elige un número del 1 al 5.");
            }

        } while (opcion != 5); // El bucle se repite MIENTRAS la opción NO sea 5

        teclado.close(); // Cerramos el teclado al terminar el programa
    }
}
