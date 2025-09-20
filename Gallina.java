/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author hugoc
 */
public class Gallina {
    
    private static int SEQ = 1;
    private final int idGallina; 
    private int edad;             
    private int huevosPuestos;

    // Constructor SIN id: se asigna solo
    public Gallina(int edadInicial) {
        if (edadInicial < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.idGallina = SEQ++;    
        this.edad = edadInicial;
        this.huevosPuestos = 0;
    }

    // Métodos 
    public void ponerHuevo() {
        huevosPuestos++;
    }

    public void envejecer() {
        edad++;
    }

    public void mostrarEstado() {
        System.out.println("Gallina #" + idGallina +
                " | Edad: " + edad +
                " | Huevos puestos: " + huevosPuestos);
    }

    // Getters 
    public int getIdGallina() { return idGallina; }
    public int getEdad() { return edad; }
    public int getHuevosPuestos() { return huevosPuestos; }

    // Setters
    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa.");
        this.edad = edad;
    }

    public void setHuevosPuestos(int huevosPuestos) {
        if (huevosPuestos < 0) throw new IllegalArgumentException("Los huevos puestos no pueden ser negativos.");
        this.huevosPuestos = huevosPuestos;
    }
}