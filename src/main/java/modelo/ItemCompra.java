/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class ItemCompra {
    private String productoNombre;
    private double precio;
    private int tiempoMs;

    public ItemCompra(String productoNombre, double precio, int tiempoMs) {
        this.productoNombre = productoNombre;
        this.precio = precio;
        this.tiempoMs = tiempoMs;
    }

    public String getProductoNombre() { return productoNombre; }
    public double getPrecio() { return precio; }
    public int getTiempoMs() { return tiempoMs; }
}