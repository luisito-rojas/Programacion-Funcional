package _8Optional;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        //ofNullable, of(), isEmpty(): Todos son metodos estaticos de la clase Optional

        //ofNullable() puede recibir un valor o puede recibir un null
        Optional<String> stringNull = Optional.ofNullable(null);

        if(stringNull.isEmpty()){
            System.out.println("El valor es vacio");
        }
        if(stringNull == null){
            System.out.println("El valor es null");
        }

        System.out.println("==============================================");

        //of() Tiene que recibe un valor, si rebibe un null nos va a mandar un NullPointerException
        Optional<String> cadena = Optional.of("Chalis");

        if(cadena.isEmpty()){
            System.out.println("El valor es vacio");
        }
        else{
            System.out.println("El valor es null");
        }

        System.out.println("==============================================");
        //empty(): Nos genera un objeto vacio de tipo String
        Optional<String> cadena2 = Optional.empty();

        if(cadena2.isEmpty()){
            System.out.println("El valor es vacio");
        }
        else{
            System.out.println("El valor es null");
        }





    }
}
