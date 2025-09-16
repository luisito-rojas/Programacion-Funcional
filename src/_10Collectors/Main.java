package _10Collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
public class Main {

    public static void main(String[] args) {


        //metodo Collectors.toList
        //convierte el resultado en una lista
        List<String> nombres = List.of("Mariana", "Pollo", "Alejandra", "Chalis", "Martitha", "Luis");
        List<String> nombresConA = nombres.stream()
                .filter(i -> i.contains("a"))
                .collect(Collectors.toList());

        System.out.println(nombresConA);

        System.out.println("==============================================================");

        //metodo Colectors.toSet
        //convierte el resultado en una collection de tipo  set (no permite valors repetidos)
        List<String> lenguajes = List.of("Java", "Python", "C#", "GO", "Python", "Javascript", "Java");
        Set<String> sinRepetidos = lenguajes.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        System.out.println(sinRepetidos);


        //El metodo .joining() va a unir en una sola cadena todos los elementos de la lista separados
        //por el caracter que le pasemos por parametro dentro del joining()
        System.out.println("==============================================================");
        List<String>sgbd = List.of("MySQL", "PostreSQL", "Oracle", "SQLite");
        String separados = sgbd.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(" | "));
        System.out.println(separados);


        System.out.println("==============================================================");
        //Collectors.counting(): Nos va a regresar la cantidad de paises que comienzan con L
        List<String>paises = List.of("Lituania", "España", "Argentina", "Laos", "Peru", "Mexico");
        Long cantidadConL = paises.stream()
                .filter(i -> i.startsWith("L"))
                .collect(Collectors.counting());

        System.out.println("Cantidad de paises con L: " + cantidadConL);

        System.out.println("==============================================================");
        //Collectors.partitioningBy nos va a separar en un map las edades mayoresy menores de 18
        List<Integer> edades = List.of(13, 15, 20, 21, 35, 33, 32, 48, 57, 12, 10);
        Map<Boolean, List<Integer>> mayores = edades.stream()
                .collect(Collectors.partitioningBy( i -> i>=18));

        System.out.println(mayores);

        System.out.println("==============================================================");
    }
}
