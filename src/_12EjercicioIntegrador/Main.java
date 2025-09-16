package _12EjercicioIntegrador;

import _12EjercicioIntegrador.logica.Producto;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        //Este es un Array que lo convertimos a lista
        List<Producto> productos = Arrays.asList(
                new Producto("Manzana", "frutas", 1, 2.5),
                new Producto("Leche", "lacteos", 2, 1.2),
                new Producto("Pan", "panaderia", 5, 1.0),
                new Producto("Yogurth", "lacteos", 3, 1.8),
                new Producto("Pera", "frutas", 4, 3.0),
                new Producto("Naranja", "frutas", 6, 2.0),
                new Producto("Queso", "lacteos", 2, 3.5),
                new Producto("Manteca", "lacteos", 1, 2.2),
                new Producto("Harina", "panaderia", 3, 1.5),
                new Producto("Arroz", "alimentos", 4, 1.8),
                new Producto("Tomate", "frutas", 5, 1.2),
                new Producto("Lechuga", "verduras", 2, 0.9),
                new Producto("Pescado", "pescaderia", 1, 4.0),
                new Producto("Pollo", "carnes", 3, 5.0),
                new Producto("Carne", "carnes", 2, 6.5)
        );

        //1.- filtrar productos de la categoria "frutas"
        List<Producto> listaFrutas = productos.stream()
                .filter(i -> i.getCategoria().equals("frutas"))
                .collect(Collectors.toList());
        System.out.println("Productos que son frutas: " + listaFrutas);

        System.out.println("=====================================================================");

        //2.- Calcular el precio total de los productos en "lacteos"
        double totalLacteos = productos.stream()
                .filter(i -> i.getCategoria().equals("lacteos"))
                .mapToDouble(Producto::getPrecio)
                .sum();
        System.out.println("La suma total de los precios de los lacteos es: " + totalLacteos);

        System.out.println("=====================================================================");

        //3.- Obtener el producto con el precio mas bajo
        //Como ya sabemos que vamos a buscar un producto con todos sus datos
        //Los Comparators son interfaces especiales de java que se utilizan para comparar 2 elementos y en base a eso
        // obtener un orden
        Producto productoMasBarato = productos.stream()
                .min(Comparator.comparingDouble(Producto ::getPrecio))
                .orElse(null);
        System.out.println("El producto con el precio mas bajo es el/la " + productoMasBarato.getNombre() + " con el precio de " +
                productoMasBarato.getPrecio());


        System.out.println("=====================================================================");

        /*
        4.- Agrupar los productos por categoria
        - Si estams hablando de agrupamientos nosotros ya sabemos que tenemos que hacer un stream() de todos nuestros productos pero
         una vez que ya tengamos el stream vamos a tener que separar nuestros productos en base a la categoria que tengan, si vamos
         a separar vamos a utilizar Collector
        */

        Map<String, List<Producto>> productoPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria));
        System.out.println("Productos agrupados por categoria: " + productoPorCategoria);

        System.out.println("=====================================================================");

        /*
        5.- Calcular el precio promedio de los productos por categoria
        - Podemos usar parallel streams
        */
        Map<String, Double> promedioPorCategoria = productos.parallelStream()
                        .collect(Collectors.groupingBy(Producto :: getCategoria,
                                 Collectors.averagingDouble(i -> i.getPrecio())
                                ));
        System.out.println("El precio promedio por categoria es: " + promedioPorCategoria);

        System.out.println("=====================================================================");

        /*
        6.- Obtener la categoria con el precio promedio mas alto
        */

        String categoriaMasCara = promedioPorCategoria.entrySet().parallelStream()
                        .max(Comparator.comparingDouble(Map.Entry :: getValue))
                                .map(Map.Entry :: getKey)
                                        .orElse("No disponible");
        System.out.println("La categoria con el precio promedio mas alto es: " + categoriaMasCara);


        System.out.println("=====================================================================");
    }
}
