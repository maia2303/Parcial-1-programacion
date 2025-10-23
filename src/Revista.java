public class Revista extends Publicacion implements Prestamo {
    private int numeroEdicion;

    public Revista (int numeroEdicion, String codigo, String titulo, int anioPublicacion) {
        super(codigo, titulo, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }
    public int getNumeroEdicion() {
        return numeroEdicion;
    }
    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String mostrarDatos() {
        return "Revista: [" + getTitulo() + "] " + " -Edicion N° [" + getNumeroEdicion() + "] " + " -Año [" + getAnioPublicacion() + "]";
    }

    public String tipoPrestamo() {
        return "Préstamo por 7 días";
    }


    
}
