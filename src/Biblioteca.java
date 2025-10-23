public class Biblioteca {
    public void ordenarPorAnio(Publicacion[] lista) {
        for(int i= 0; i < lista.length - 1; i++) {
            for(int j = 0; j < lista.length -1 -i; j++) {
                 if(lista[j].getAnioPublicacion() > lista[j + 1].getAnioPublicacion()){
                  Publicacion aux = lista[j];
                    lista[j] = lista[j+1];
                    lista[j+1] = aux;
                }
            }
        }

    }
    
    public static Publicacion buscarPorTitulo(Publicacion[] lista, String titulo) {
        if(titulo == null || titulo.trim().isEmpty()) {
            System.out.println("Debes ingresar un titulo para buscar.");
            return null;
        } else {
            System.out.println("Buscando " + titulo);
        }
        for(int i = 0; i < lista.length; i++) {
            Publicacion p = lista[i];
            if (p.getTitulo().equalsIgnoreCase(titulo.trim())) {
                System.out.println("Titulo encontrado " + p.getTitulo());
                return p;
            }
        }
         System.out.println("Titulo " + titulo + " no encontrado.");
        return null;
    }
            
}