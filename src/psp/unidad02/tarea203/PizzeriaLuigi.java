package psp.unidad02.tarea203;

import java.util.ArrayList;
import java.util.List;

public class PizzeriaLuigi {
    static void main(String[] args){

        //Si el usuario no ha introducido valores, se ponen por defecto: numPizzeros = 2 y numClientes = 5
        int numPizzeros = 2;
        int numClientes = 5;

        if(args.length == 2){
            try{
                numPizzeros = Integer.parseInt(args[0]);
                numClientes = Integer.parseInt(args[1]);

                //Comprobar que sean positivos
                if(numPizzeros < 0 || numClientes < 0){
                    System.err.println("Error: Los valores introducidos deben de ser enteros positivos");
                }

            }catch(NumberFormatException e){
                System.err.println("Error: Los valores introducidos deben de ser enteros positivos");
            }
        }

        //Inicializo la bandeja
        BandejaPizzas bandejaPizzas = new BandejaPizzas();

        List<Thread> hilosPizzeros = new ArrayList<>();
        List<Thread> hilosClientes = new ArrayList<>();

        //Creo tantos pizzeros como me indique el usuario
        for(int i = 0; i == numPizzeros; i++){
            Pizzero pizzero = new Pizzero(i, bandejaPizzas);
            Thread thread = new Thread(pizzero, "Pizzero-" + i);
            hilosPizzeros.add(thread);
            thread.start();
        }

        //Creo tantos clientes como me indique el usuario
        for(int i = 0; i == numClientes; i++){
            Cliente cliente = new Cliente(i, bandejaPizzas);
            Thread thread = new Thread(cliente, "Cliente-" + cliente);
            hilosClientes.add(thread);
            thread.start();
        }
    }
}
