/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package tp3;

/**
 *
 * @author hugoc
 */
public class Tp3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ////////------------------------------------------------/////////
        ////////Ejercicio N:1
        System.out.println("== Ejercicio 1 ==");
       Estudiante estudiante = new Estudiante();
    
    // Asigno valores usando los setters
    estudiante.setNombre("Hugo");
    estudiante.setApellido("Catalan");
    estudiante.setCurso("Programación 2");
    estudiante.setNota(8);
    
    // Muestro la informacion
    estudiante.mostrarInfo();
    estudiante.subirCalificacion(10);
    estudiante.mostrarInfo();
    estudiante.bajarCalificacion(1);
    estudiante.mostrarInfo();
    
    
    
    
    
     ////////------------------------------------------------/////////
    ////////Ejercicio N:2
     System.out.println("== Ejercicio 2 ==");
Mascota m1 = new Mascota("Terri", "Perro", 3);
Mascota m2 = new Mascota("Mishi", "Gato", 2);

// Tercera mascota 
Mascota m3 = new Mascota();
m3.setNombre("Nico");
m3.setEspecie("Perro");
m3.setEdad(1);



m1.mostrarInfo();
m2.mostrarInfo();
m3.mostrarInfo();

// Simular paso del tiempo 
m3.cumplirAnio();
m3.cumplirAnio(); 

System.out.println("== Luego de simular el tiempo ==");
m3.mostrarInfo(); // verificar cambios

////////------------------------------------------------/////////
////////Ejercicio N:3

System.out.println("== Ejercicio 3 ==");

Libro libro = new Libro("El Programador de Argentina", "Hugo Catalan", 2004);
libro.mostrarInfo();

// Que pasa si esta fuera de rango
try {
    libro.setAnioPublicacion(3000); // fuera de rango -> lanza excepción
} catch (IllegalArgumentException e) {
    System.out.println("Error al actualizar año: " + e.getMessage());
}

// Intento válido
libro.setAnioPublicacion(2000);

// Estado final
libro.mostrarInfo();

////////Ejercicio N:4
System.out.println("== Ejercicio 4 ==");

        Gallina g1 = new Gallina(6);
        Gallina g2 = new Gallina(10);

        // Simular acciones
        g1.envejecer();
        g1.envejecer();
        g1.ponerHuevo();
        g1.ponerHuevo();
        g1.ponerHuevo();

        g2.envejecer();
        g2.ponerHuevo();

        // Mostrar estado final
        System.out.println("=== Estado de la granja ===");
        g1.mostrarEstado();
        g2.mostrarEstado();
        
        
    ////////Ejercicio N:5
System.out.println("== Ejercicio 5 ==");
   // nave con 50 unidades de combustible
        NaveEspacial nave = new NaveEspacial("Andrómeda", 50);

        //  Despegar
        nave.despegar();

        //  Intentar avanzar sin recargar (pido más de lo que tiene para forzar la validación)
        nave.avanzar(80); // debería avisar "combustible insuficiente"

        //  Recargar y avanzar correctamente
        nave.recargarCombustible(60); // intenta pasar el máximo -> se limita a 100
        nave.avanzar(70);             // ahora sí debería poder

        // Mostrar estado final
        nave.mostrarEstado();
    }}

    

