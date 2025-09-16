package _2ClasesAnonimas.ejemplo2;

public class Main {

    public static void main(String[] args) {

        //No es necesario importar la clase Animal
        Animal perro = new Animal(){

            @Override
            public void hacerSonido(){
                System.out.println("Yo hago Guauu, guau");
            }

        };
        perro.hacerSonido();

    }
}
