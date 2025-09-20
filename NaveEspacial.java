/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author hugoc
 */
public class NaveEspacial { 
    
// Límite del tanque y consumo por unidad de distancia
    private static final int MAX_COMBUSTIBLE = 100;
    private static final int CONSUMO_POR_UNIDAD = 1;

    private String nombre;
    private int combustible;
    private boolean enVuelo;

    public NaveEspacial(String nombre, int combustibleInicial) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (combustibleInicial < 0) {
            throw new IllegalArgumentException("El combustible inicial no puede ser negativo.");
        }
        this.nombre = nombre;
        this.combustible = Math.min(combustibleInicial, MAX_COMBUSTIBLE);
        this.enVuelo = false;
    }

    public void despegar() {
        if (enVuelo) {
            System.out.println("La nave ya está en vuelo.");
            return;
        }
        if (combustible <= 0) {
            System.out.println("No hay combustible para despegar.");
            return;
        }
        enVuelo = true;
        System.out.println( nombre + " ha despegado.");
    }

    public boolean avanzar(int distancia) {
        if (distancia <= 0) {
            System.out.println("La distancia debe ser positiva.");
            return false;
        }
        if (!enVuelo) {
            System.out.println("La nave debe despegar antes de avanzar.");
            return false;
        }
        int costo = distancia * CONSUMO_POR_UNIDAD;
        if (costo > combustible) {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " unidades. " +
                               "Necesitas " + costo + " y solo tienes " + combustible + ".");
            return false;
        }
        combustible -= costo;
        System.out.println(nombre + " avanzó " + distancia + " unidades. Combustible restante: " + combustible + "/" + MAX_COMBUSTIBLE + ".");
        return true;
    }

    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a recargar debe ser positiva.");
            return;
        }
        if (combustible == MAX_COMBUSTIBLE) {
            System.out.println("El tanque ya está lleno.");
            return;
        }
        int antes = combustible;
        combustible = Math.min(combustible + cantidad, MAX_COMBUSTIBLE);
        int cargadoReal = combustible - antes;
        int sobrante = cantidad - cargadoReal;

        System.out.println("Recargadas " + cargadoReal + " unidades. Tanque: " + combustible + "/" + MAX_COMBUSTIBLE + ".");
        if (sobrante > 0) {
            System.out.println("No se pudieron cargar " + sobrante + " unidades para no exceder el límite.");
        }
    }

    public void mostrarEstado() {
        System.out.println("=== Estado de la nave ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + MAX_COMBUSTIBLE);
        System.out.println("En vuelo: " + (enVuelo ? "Si" : "No"));
        System.out.println("=========================");
    }

    // Getters/Setters básicos (opcionales)
    public String getNombre() { return nombre; }
    public int getCombustible() { return combustible; }
    public boolean isEnVuelo() { return enVuelo; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido.");
        this.nombre = nombre;
    }
}