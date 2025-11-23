/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int tiempoMs;

    public Producto(int id, String nombre, double precio, int tiempoMs) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.tiempoMs = tiempoMs;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getTiempoMs() { return tiempoMs; }

    @Override
    public String toString() {
        return id + " - " + nombre + " | $" + precio + " | " + tiempoMs + " ms";
    }
}