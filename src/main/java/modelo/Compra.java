/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

public class Compra {
    private int id;
    private Cliente cliente;
    private List<ItemCompra> items;
    private long tiempoTotalMs;
    private double total;

    public Compra(Cliente cliente, List<ItemCompra> items) {
        this.cliente = cliente;
        this.items = items;
        this.total = items.stream().mapToDouble(ItemCompra::getPrecio).sum();
        this.tiempoTotalMs = items.stream().mapToLong(ItemCompra::getTiempoMs).sum();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public List<ItemCompra> getItems() { return items; }
    public long getTiempoTotalMs() { return tiempoTotalMs; }
    public double getTotal() { return total; }
}