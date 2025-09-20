package tp3;

public class Mascota {
   
    private String nombre;
    private String especie;
    private int    edad; 

    // Constructores
    public Mascota() { }
    
    public Mascota(String nombre, String especie, int edad) {
        setNombre(nombre);
        setEspecie(especie);
        setEdad(edad);
    }

    // Getters
    public String getNombre()  { return nombre; }
    public String getEspecie() { return especie; }
    public int getEdad()       { return edad; }

    // Setters con validación simple y valor por defecto si es nulo o vacio
    public void setNombre(String nombre) {
        this.nombre = (nombre != null && !nombre.isBlank()) ? nombre : "Sin Nombre";
    }
    public void setEspecie(String especie) {
        this.especie = (especie != null && !especie.isBlank()) ? especie : "Sin Especie";
    }
    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa.");
        this.edad = edad;
    }

    // Métodos requeridos
    public void cumplirAnio() { setEdad(this.edad + 1); }

    // Mostrar info
    @Override
    public String toString() {
        return "Mascota: " + nombre + " (" + especie + "), edad: " + edad;
    }
    public void mostrarInfo() { System.out.println(toString()); }
}
