package _6Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

//================================================================================================
/*
Aquí creamos un ArrayList vacío.
Es mutable: puedes agregar, eliminar, modificar elementos libremente (add(), remove(), etc.).
Su tamaño puede crecer o disminuir dinámicamente.
*/
        List<String> familia = new ArrayList<>();
        familia.add("Mariana");
        familia.add("Martha Mariana");
        familia.add("Chalinito");
        familia.add("Luis");

        //sentencia las intermedias son opcionales y las terminales son obligatorias
        familia.stream().forEach(System.out::println);
//================================================================================================
        System.out.println();

/*- Si creamos la lista con ArrayList<>() tendriamos que usar el metodo .add() para agregar cada
    pais
  - En cambio si la creamos con Arrays.asList() dentro de los parentesis podemos agregarle todo los
    paises
  - Arrays.asList) Crea una lista a partir de un arreglo.
  - Tamaño fijo → No puedes agregar ni eliminar elementos (lanza UnsupportedOperationException).
  - Sí puedes modificar los elementos existentes (porque está respaldada por el arreglo).


*/
        List<String> paises = Arrays.asList(
          "España", "Mexico", "Argentina", "Francia", "Italia", "Alemania",
          "Portugal", "Chile", "Colombia", "Peru");
// Vamos a filtrar la lista de los paises que contengan alguna a
        paises.stream()
        //sentencia intermedia
                .filter(pais -> pais.toLowerCase().contains("a"))
                .forEach(System.out::println);
    }

}
