package _2ClasesAnonimas.ejemplo3;

public class Main {

    public static void main(String[] args) {

/*
- Creamos una clase que se llamara Vehiculo pero esta clase no tendra ni atributos ni metodos
- Desde nuestra clase principal dentro del metodo main, solo construimos un objeto (sin nombre)
 de la clase Vehiculo() y abrimos llaves
- Dentro del objeto Vehiculo() creamos sus atributos privados y un metodo que cuando lo llamemos
  solo nos imprimira algo por consola
- En la llave de cierre de donde creamos nuestro objeto (sin nombre) de la clase Vehiculo() con un
  punto mandamos a llamar al metodo manejar
*/

        new Vehiculo(){
            private int numllantas;
            private int numPasajeros;
            private String marca;

            public void manejar(){
                System.out.println("Yupii voy manejando");
            }
        }.manejar();
    }

}
