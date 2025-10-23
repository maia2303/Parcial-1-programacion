public class App {

    public static void main (String[] args){
        Prestamo miPrestamo = new Prestamo(); 
        Libro lib1 = new Libro("Jane Austen", "BB5o", "Orgullo y prejuicio", 1995);
        System.out.println("-Mostrar Libro Prestado:");
        miPrestamo.mostrarPrestamos(lib1);
        Revista rev1 = new Revista(5, "bbb8", "Para ti", 2009);
        System.out.println("Mostrar Revista Prestada:");
        miPrestamo.mostrarPrestamos(rev1);
        System.out.println("Libros prestados");
        Publicacion[] listaPrestamos = {lib1, rev1};
        Usuario ana = new Usuario("Ana Gómez", listaPrestamos);
        ana.mostrarPrestamos();
    }
}