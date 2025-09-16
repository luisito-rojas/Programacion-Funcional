package _7PruebaTecnica;

import _7PruebaTecnica.logica.Auto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {


    public static void main(String[] args) {

        List<Auto> listaAutos = Arrays.asList(
                new Auto("Volkswagen", "Amarok", 25000),
                new Auto("Volkswagen", "Taos", 32000),
                new Auto("Chevrolet", "Onix", 22000),
                new Auto("Chevrolet", "Tracker", 30000),
                new Auto("Fiat", "Cronos", 21000),
                new Auto("Fiat", "Pulse", 24000),
                new Auto("Toyota", "Corolla", 28000),
                new Auto("Toyota", "Yaris", 23000),
                new Auto("Renault", "Stepway", 25000),
                new Auto("Renault", "Duster", 20000),
                new Auto("Nissan", "Versa", 25000)
                );

        System.out.println("1.- Ordenar por precio de mayor a menor mediante un sort");
/*
- Creamos una nueva lista que tendra los autos ordenados por precio de menor a mayor
- Con la nueva lista mandamos a llamara al metodo sort y dentro de sus parentesis mandamos a llamar
  a la clase Comparator y a su metodo comparing y en sus parentesis mandamos a llamar a la clase
  Auto y con los :: mandamos a llamar a su metodo getPrecio sin los parentesis
- Con la nueva lista mandamos a llamar al su metodo forEach y en sus parentesis mandamos a llamar al
  metodo System.ut y con los :: mandamos a llamar a su metodo println
*/

        List<Auto> ordenPrecio = new ArrayList<>(listaAutos);
        ordenPrecio.sort(Comparator.comparing(Auto::getPrecio));
        ordenPrecio.forEach(System.out::println);


        System.out.println("============================================================================");
        System.out.println("2.- Ordenar por marca y luego por precio usando sorted (streams)");
//
/*
- Diferencia entre los metodos sort y sorted
- sort() :
    - Pertenece a la clase Collections o a la clase Arrays.
    - Es un metodo propio de las listas y si lo utilizamos es para sobreescribir la lista original
- sorted()
    - es un metodo propio de los streams
    - Es un método de la API de Streams (java.util.stream.Stream).
    - Se usa dentro de un flujo de datos para devolver un nuevo Stream ordenado.
    - No modifica la colección original, sino que genera un flujo ordenado.
*/
        listaAutos.stream()
                .sorted(Comparator
                        .comparing(Auto::getMarca)
                        .thenComparing(Auto::getPrecio))
                .forEach(System.out::println);

        System.out.println("============================================================================");
        System.out.println("3.- Autos cuyo precio no supere los 23000 (Aqui utilizamos Streams, lambdas y referencia a metodos) ");

        listaAutos.stream()
                .filter(i -> i.getPrecio() <= 23000)
                .forEach(System.out::println);

        System.out.println("============================================================================");
        System.out.println("4.- Filtrado de autos de marca Chevrolet o Volkswagen ");
        //4.-

        listaAutos.stream()
                .filter(i -> i.getMarca().equals("Chevrolet") || i.getMarca().equals("Volkswagen"))
                .forEach(System.out::println);


        System.out.println("============================================================================");
        System.out.println("5.- Filtrado de autos cuyo modelo contiene al menos una 'a' ");

        listaAutos.stream()
                .filter(i -> i.getModelo().toLowerCase().contains("a"))
                .forEach(System.out::println);



    }

}
