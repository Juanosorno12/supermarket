package vista;

import modelo.DAO.*;
import modelo.DAO.*;
import modelo.*;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductoDAO productoDAO = new ProductoDAOImpl();
        ClienteDAO clienteDAO = new ClienteDAOImpl();
        CompraDAO compraDAO = new CompraDAOImpl();

        try {
            // cargar catálogo
            List<Producto> catalogo = productoDAO.obtenerTodos();

            while (true) {
                System.out.println("\n=== MENU ===");
                System.out.println("1) Registrar cliente manual y cobrar ahora (caja manual)");
                System.out.println("2) Encolar clientes (manual) y procesar fila (una cajera)");
                System.out.println("3) Mostrar catalogo");
                System.out.println("4) Agregar producto al catalogo");
                System.out.println("0) Salir");
                System.out.print("Opción: ");
                int opt = Integer.parseInt(sc.nextLine().trim());

                if (opt == 0) {
                    System.out.println("Saliendo...");
                    break;
                }

                switch (opt) {
                    case 1 -> {
                        // registrar cliente
                        System.out.print("Nombre cliente: ");
                        String nombre = sc.nextLine().trim();
                        Cliente c = new Cliente(0, nombre);
                        int id = clienteDAO.insertar(c);
                        c = clienteDAO.buscarPorId(id);
                        // formar carrito
                        List<Producto> carrito = seleccionarProductos(sc, productoDAO);
                        c.setProductos(carrito);
                        // procesar inmediatamente por la cajera (se crea hilo pero serial porque esperamos join)
                        Thread t = new Thread(new Cajera(c, compraDAO));
                        t.start();
                        t.join();
                    }
                    case 2 -> {
                        // Encolar varios clientes y procesar uno por uno con la cajera única
                        List<Cliente> cola = new ArrayList<>();
                        System.out.print("¿Cuántos clientes desea encolar? ");
                        int n = Integer.parseInt(sc.nextLine().trim());
                        for (int i = 0; i < n; i++) {
                            System.out.print("Nombre cliente " + (i+1) + ": ");
                            String nombre = sc.nextLine().trim();
                            Cliente c = new Cliente(0, nombre);
                            int id = clienteDAO.insertar(c);
                            c = clienteDAO.buscarPorId(id);
                            List<Producto> carrito = seleccionarProductos(sc, productoDAO);
                            c.setProductos(carrito);
                            cola.add(c);
                        }
                        System.out.println("\nProcesando cola con una sola cajera...");
                        for (Cliente cliente : cola) {
                            Thread t = new Thread(new Cajera(cliente, compraDAO));
                            t.start();
                            t.join(); // ensure sequential: one customer finishes before next
                        }
                    }
                    case 3 -> {
                        catalogo = productoDAO.obtenerTodos();
                        System.out.println("\nCATALOGO:");
                        catalogo.forEach(p -> System.out.println(p.toString()));
                    }
                    case 4 -> {
                        System.out.print("Nombre producto: ");
                        String pn = sc.nextLine().trim();
                        System.out.print("Precio: ");
                        double pr = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Tiempo en ms (ej: 800): ");
                        int tm = Integer.parseInt(sc.nextLine().trim());
                        Producto p = new Producto(0, pn, pr, tm);
                        int newId = productoDAO.insertar(p);
                        System.out.println("Producto agregado con id=" + newId);
                        catalogo = productoDAO.obtenerTodos();
                    }
                    default -> System.out.println("Opción inválida.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }

    // Helper: seleccionar productos por consola (regresa List<Producto>)
    private static List<Producto> seleccionarProductos(Scanner sc, ProductoDAO productoDAO) throws Exception {
        List<Producto> catalogo = productoDAO.obtenerTodos();
        List<Producto> seleccion = new ArrayList<>();
        while (true) {
            System.out.println("\nCatálogo:");
            for (Producto p : catalogo) System.out.println(p.toString());
            System.out.print("Ingrese ID del producto (0 terminar): ");
            int idp = Integer.parseInt(sc.nextLine().trim());
            if (idp == 0) break;
            Producto sel = productoDAO.buscarPorId(idp);
            if (sel == null) System.out.println("ID inválido.");
            else {
                seleccion.add(sel);
                System.out.println("Producto agregado al carrito.");
            }
        }
        return seleccion;
    }
}