package tp3;

import java.time.Year;

public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    // Constructores
    public Libro() { }
    
    public Libro(String titulo, String autor, int anioPublicacion) {
        setTitulo(titulo);
        setAutor(autor);
        setAnioPublicacion(anioPublicacion);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor()  { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    // Setters 
    public void setTitulo(String titulo) {
        this.titulo = (titulo != null && !titulo.isBlank()) ? titulo : "Sin titulo";
    }
    public void setAutor(String autor) {
        this.autor = (autor != null && !autor.isBlank()) ? autor : "Sin Autor";
    }
    
    // 1440 se considera una fecha estimada de la impresion moderna segun encontre
    public void setAnioPublicacion(int anio) {
        int actual = Year.now().getValue();
        if (anio < 1440 || anio > actual) {
            throw new IllegalArgumentException(
                "Año inválido: " + anio + ". Debe estar entre 1440 y " + actual + "."
            );
        }
        this.anioPublicacion = anio;
    }

    // Mostrar info
    @Override
    public String toString() {
        return "\"" + titulo + "\" de " + autor + " (" + anioPublicacion + ")";
    }
    public void mostrarInfo() { System.out.println(toString()); }
}
