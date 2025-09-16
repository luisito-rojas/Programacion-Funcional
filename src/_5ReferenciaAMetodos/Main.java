package _5ReferenciaAMetodos;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
/*
La Clase Function
-Recibe un parametro de entrada y uno de salida
*/
        Function<Integer, String> convertidor = String::valueOf;
        String resultado = convertidor.apply(35);
        System.out.println("El resultado es: " + resultado );


//==========================================================================================
        //estamos acostumbrados a realizarlo asi
        Persona p1 = new Persona();
        p1.nombre= "Chalinito Valentin";
        p1.saludar();
//==========================================================================================
        //Referencia a un metodo de instancia de un objeto
/*
- Runnable es una interface funcional para cuando tenemos que ejecutar cosas pero no esperamos una
  respuesta
- Creamos un objeto de la clase
- Con la ayuda del objeto que construimos le damos un valor al atributo de nombre
- Declaramos una variable de referencia del tipo Runneable y le decimos que esto va a ser igual a
  mandamos a llamar al objeto de tipo Persona :: y mandamos a llamar al metod saludar que se encuentra
  en la clase Persona
- Con la ayuda de la variable de referencia del tipo Runneable mandamos a llamara su metodo run()
*/

        Persona p2 = new Persona();
        p2.nombre= "Martha Mariana";
        Runnable saludo = p2::saludar;
        saludo.run();

//==========================================================================================
/*Referencia a un Constructor
- BiFunction es una interfaz funcional del paquete java.util.function introducida en Java 8.
- Representa una función que recibe dos argumentos y devuelve un resultado.

 */

        BiFunction<String, Double, Persona2> crearPersona = Persona2::new;
        Persona2 persona2 = crearPersona.apply("Luisito", 1.66);
        System.out.println("La persona es: " + persona2);

        // Concatenar un String con un número
        BiFunction<String, Integer, String> concat = (texto, numero) -> texto + numero;

        String res = concat.apply("Edad: ", 25);
        System.out.println(res); // "Edad: 25"

/*
- Además de apply, BiFunction tiene un método por defecto muy útil:
    andThen(Function<? super R, ? extends V> after)
- Permite encadenar otra función para aplicar después.
*/
        BiFunction<Integer, Integer, Integer> suma = (a, b) -> a + b;

        // Después de sumar, multiplico el resultado por 2
        Function<Integer, Integer> multiplicarPorDos = x -> x * 2;

        int resultado2 = suma.andThen(multiplicarPorDos).apply(3, 4);

        System.out.println("Resultado: " + resultado2); // (3+4) * 2 = 14


//==========================================================================================
        //Referencia a un metodo de instancia de un objeto arbitrario
        List<Persona2> personas = new ArrayList<>();
        personas.add(new Empleado());
        personas.add(new Gerente());
        personas.add(new Empleado());
        personas.add(new Gerente());

        personas.forEach(Persona2::saludar);
    }
}
