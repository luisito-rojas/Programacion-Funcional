package _3FuncionesLambda.segundo_ejemplo;

public class Main {

    public static void main(String[] args) {
/*
- Tenemos una interface Mensajero con un solo metodo abstracto emitirMensaje() y con la anotacion
  @FunctionalInterface
- Dentro de la clase que tienen el metodo main vamos a crear la funcion lamda
- Creamos una variable de la clase Mensajero y le decimos que va a ser igual a
  la variable que recibimos por parametro, una flecha y abrimos llaves
  * Imprimimos una cadena de texto
  * Cerramos las llaves y le colocamos ;
- Con el objeto de tipo Mensajero mandamos a llamar al metodo emitirMensaje();
*/

        Mensajero lambdaMensaje = nombre -> {
            System.out.println("Te amo " + nombre);
            };
        lambdaMensaje.emitirMensaje("Chalis");
    }

}
