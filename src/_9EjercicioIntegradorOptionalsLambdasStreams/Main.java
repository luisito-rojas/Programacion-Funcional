package _9EjercicioIntegradorOptionalsLambdasStreams;

import _8Optional.logica.Cliente;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        List<Cliente> listaClientes = obtenerClientes();

        System.out.println("Bienvenido a envios LR");
        System.out.print("Ingrese el numero de cliente a enviar un paquete: ");
        Scanner entrada = new Scanner(System.in);
        Long numero = entrada.nextLong();

        Optional<Cliente> cliente = buscarCliente(numero, listaClientes);
        //verificar cliente
        if(cliente.isPresent()) {
            Optional<String> direccion = buscarDireccion(cliente);
            if(direccion.isPresent()){
                System.out.println("La direccion del cliente es: " + direccion.get());
            }
            else{
                System.out.println("Este cliente no tiene direccion");
            }
        }
        else{
            System.out.println("El cliente en cuestion no existe");
        }


    }//lave del cierre del main

    private static Optional<String> buscarDireccion(Optional<Cliente> cliente) {
        return cliente.map(Cliente::getDireccion);


    }

    private static Optional<Cliente> buscarCliente(Long numero, List<Cliente> listaClientes) {
        return listaClientes.stream()
                .filter(i -> i.getNumCliente().equals(numero))
                .findFirst();

    }


    private static List<Cliente> obtenerClientes(){
//utilizamos el asList() para crear los objetos y agregarlos a la lista
// si los quisieramos agregar a la lista con new ArrayList<>(); tendriamos que crear el objeto y agregarlos cada uno con el
// metodo .add()
        List<Cliente> clientes = Arrays.asList(
                new Cliente(1L, "Juan", "Pérez", null, "1111-1111"),
                new Cliente(2L, "María", "Gómez", "Av. Siempre Viva 742", "2222-2222"),
                new Cliente(3L, "Carlos", "López", "Mitre 100", "3333-3333"),
                new Cliente(4L, "Lucía", "Martínez", "Belgrano 456", "4444-4444"),
                new Cliente(5L, "Ana", "Fernández", "San Martín 789", "5555-5555"),
                new Cliente(6L, "Pedro", "Sánchez", null, "3333-4444"),
                new Cliente(7L, "Laura", "Díaz", "Corrientes 202", "7777-7777"),
                new Cliente(8L, "Diego", "Ramírez", null, "8888-8888"),
                new Cliente(9L, "Suscribite", "Todocode", "Internet 404", "9999-9999"),
                new Cliente(10L, "Valeria", "Acosta", null, "0000-0000")
        );
        return clientes;
    }





}
