public class Usuario {
    private String nombre;
   
    private Publicacion[] lista;
    public Usuario(String nombre, Publicacion[] lista) {
        this.nombre = nombre;
        this.lista = lista;
    }
    public String getNombre() {
        return nombre;
    }
    public Publicacion[] getLista() {
        return lista;
    }
    public void mostrarPrestamos() {
        System.out.println("--- Préstamos Activos de " + nombre + " ---");
        if (lista == null || lista.length == 0) {
            System.out.println("(Ningún préstamo activo)");
            return;
        }

        for (Publicacion p : lista) {
            System.out.println("  - " + p.getTitulo() + " (" + ((Prestamo) p).tipoPrestamo() + ")");
        }
    }

}