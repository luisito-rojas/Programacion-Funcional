package _4LambdasVsClasesAnonimas;

public class Main {


    public static void main(String[] args) {

/*resuelto con clases anonimas
- Tenemos que construir un objeto
- Tenemos que sobreescribir el metodo de la interface
 */
        Operador op1 = new Operador(){

            @Override
            public int operar(int num1, int num2) {
                return  num1 + num2;
            }
        };
        System.out.println("La suma de los 2 numeros es: " + op1.operar(343, 78));


        System.out.println("==========================================================");

/*Resuelto con funciones lambdas
- Tenemos que inicializar un objeto de la interface
- Del lado derecho le tenemos que pasar las variables que nos pide por parametro
- Despues sigue la flecha y las llaves
 */
        Operador op2 = (num1, num2) -> num1 + num2;
        System.out.println("La suma de los 2 numeros es: " + op2.operar(444, 39));

//otra opcion seria
/*
        Operador op2 = (num1, num2) -> {
            return  num1 + num2;
        };
        System.out.println("La suma de los 2 numeros es: " + op2.operar(444, 39));
*/


    }

}
