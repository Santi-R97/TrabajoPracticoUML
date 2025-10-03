// Nombre: Rodriguez Santiago Gabriel
package Actividad3;

public class Libro {
    private String titulo;
    private String isbn;

    // Asociación unidireccional
    private Autor autor;

    // Agregación: se pasa una Editorial ya existente
    private Editorial editorial;

    public Libro(String titulo, String isbn, Autor autor, Editorial editorial) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;           // asociación
        this.editorial = editorial;   // agregación
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public Autor getAutor() { return autor; }
    public Editorial getEditorial() { return editorial; }

    public void setEditorial(Editorial editorial) { this.editorial = editorial; }

    @Override
    public String toString() {
        return "Libro{titulo='" + titulo + "', isbn='" + isbn +
               "', autor=" + autor + ", editorial=" + editorial + "}";
    }
}
