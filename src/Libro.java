public class Libro extends Publicacion implements Prestamo {
    private String autor;

    public Libro (String autor, String codigo, String titulo, int anioPublicacion) {
        super(codigo, titulo, anioPublicacion);
        this.autor = autor;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String mostrarDatos() {
        return "Libro: [" + getTitulo() + "] " + " -Autor: " + getAutor() + " -Año: [" + getAnioPublicacion() + "]";
    }
    public String tipoPrestamo() {
        return "Préstamo por 15 días";
    }
}
