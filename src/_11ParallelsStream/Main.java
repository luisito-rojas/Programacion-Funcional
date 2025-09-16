package _11ParallelsStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {

        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        long inicio = System.nanoTime();
        //stream secuencial
        Arrays.stream(numeros).forEach(i -> System.out.println("Secuencial: " + i));
        long fin = System.nanoTime();
        System.out.println("Tiempo secuencial =  " + (fin - inicio) + " nanosegundos");

        System.out.println("=================================================");

        // parallel stream : no respeta el orden
        inicio = System.nanoTime();
        Arrays.stream(numeros).parallel().forEach(i -> System.out.println("Parallel: " + i));
        fin = System.nanoTime();
        System.out.println("Tiempo parallel =  " + (fin - inicio) + " nanosegundos");
    }
}
