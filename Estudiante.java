package tp3;

public class Estudiante {
    // Estado pribado de los atributos
    private String nombre;
    private String apellido;
    private String curso;
    private double nota; 

    // Constructor vacio
    public Estudiante(String nombre, String apellido, String curso, double nota) {
        setNombre(nombre);
        setApellido(apellido);
        setCurso(curso);
        setNota(nota);
    }

    public Estudiante() { } //Puedo crear un objeto vacio sin asignarle los valores a los atributos

    // Getters me devuelvn el valor de los campos
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCurso() { return curso; }
    public double getNota() { return nota; }

    // Setters con validación simple y valor por defecto si es nulo o vacio
    public void setNombre(String nombre) {
        this.nombre = (nombre != null && !nombre.isBlank()) ? nombre : "Sin Nombre";
    }
    public void setApellido(String apellido) {
        this.apellido = (apellido != null && !apellido.isBlank()) ? apellido : "Sin Apellido";
    }
    public void setCurso(String curso) {
        this.curso = (curso != null && !curso.isBlank()) ? curso : "Sin Curso";
    }
    // si la nota sale del rango de 0 a 10 muestra un aviso y no lo asigna
    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
        }
        this.nota = nota;
    }

    // Métodos pedidos
    // le congo un tope a la nota sin que se pase del maximo permitido que es 10
    public void subirCalificacion(double puntos) {
        setNota(Math.min(10.0, this.nota + puntos));
    }
    //le pongo un tope minimo a la nota para que no baje del rango minimo 
    public void bajarCalificacion(double puntos) {
        setNota(Math.max(0.0, this.nota - puntos));
    }

    //este metodo devuelve una cadena que muestra los datos del estudiante
    @Override
    public String toString() {
        return nombre + " " + apellido + "  Curso: " + curso + "  Nota: " + nota;
    }
   // se encarga de mostrar la info
    public void mostrarInfo() {
        System.out.println(toString());
    }
}
