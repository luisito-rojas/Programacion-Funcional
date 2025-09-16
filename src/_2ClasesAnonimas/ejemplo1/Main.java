package _2ClasesAnonimas.ejemplo1;

public class Main {

    public static void main(String[] args) {

/*
- Creamos un objeto de la interface Saludar pero en lugar del ; abrimos llaves
- Sobreescribimos el metodo que tenemos en la interface saludo() y dentro de sus
  llaves le decimos que imprima una cadena de texto
- En la llave de cierre de donde construimos el objeto de la clase saludar
  colocamos el ;
- Con la ayuda del objeto de la interface Saludar mandamos a llamar a su metodo saludo()
*/
        Saludar miSaludo = new Saludar(){
            @Override
            public void saludo(){
                System.out.println("Hola Chalinito Valentin");
            }
        };

        miSaludo.saludo();

    }

}
