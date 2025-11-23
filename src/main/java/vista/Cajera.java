/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Cliente;
import modelo.ItemCompra;
import modelo.Compra;
import modelo.DAO.CompraDAO;

import java.util.List;

public class Cajera implements Runnable {

    private Cliente cliente;
    private CompraDAO compraDAO;

    public Cajera(Cliente cliente, CompraDAO compraDAO) {
        this.cliente = cliente;
        this.compraDAO = compraDAO;
    }

    @Override
    public void run() {
        System.out.println("\n>> Cajera inicia atención a: " + cliente.getNombre());
        List<ItemCompra> items = cliente.getProductos() == null ? List.of() : cliente.getProductos()
                .stream()
                .map(p -> new ItemCompra(p.getNombre(), p.getPrecio(), p.getTiempoMs()))
                .toList();

        long inicioCliente = System.currentTimeMillis();

        for (ItemCompra item : items) {
            System.out.println("   Procesando: " + item.getProductoNombre() + " (" + item.getTiempoMs() + " ms)");
            long inicio = System.currentTimeMillis();
            try {
                Thread.sleep(item.getTiempoMs());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            long fin = System.currentTimeMillis();
            System.out.println("   -> Tiempo real del item: " + (fin - inicio) + " ms");
        }

        long finCliente = System.currentTimeMillis();
        long tiempoTotalCliente = finCliente - inicioCliente;

        System.out.println("<< Cajera terminó con " + cliente.getNombre() + " | Tiempo total: " + tiempoTotalCliente + " ms");

        Compra compra = new Compra(cliente, items);
        compra = compra; // ya contiene total y tiempo sumado. (constructed)
        try {
            int idCompra = compraDAO.guardarCompra(compra);
            System.out.println("Compra guardada en BD con id=" + idCompra);
        } catch (Exception e) {
            System.err.println("Error guardando compra: " + e.getMessage());
        }
    }
}