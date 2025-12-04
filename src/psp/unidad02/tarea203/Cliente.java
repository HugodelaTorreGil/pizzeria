package psp.unidad02.tarea203;

import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable{

    int id;
    BandejaPizzas bandejaPizzas;

    public Cliente(int id, BandejaPizzas bandejaPizzas){
        this.id = id;
        this.bandejaPizzas = bandejaPizzas;
    }

    @Override
    public void run(){
        System.out.println("Cliente " + id + " iniciado.");
        int contadorPizzasCogidas = 0;

        while(contadorPizzasCogidas != 5) {
            System.out.println("Cliente " + id + " entrando en la tienda.");

            if(bandejaPizzas.tomarPizza() == false){
                if(contadorPizzasCogidas > 0){
                    paseoComido(contadorPizzasCogidas);
                }else{
                    paseoSinComer(contadorPizzasCogidas);
                }
            }else {
                contadorPizzasCogidas++;
                System.out.println("Cliente " + id + " toma pizza " + contadorPizzasCogidas);
                if(contadorPizzasCogidas > 0){
                    if (contadorPizzasCogidas == 5){
                        System.out.println("Cliente " + id + " ha terminado, se va a su casa");
                        break;
                    }else{
                        paseoComido(contadorPizzasCogidas);
                    }
                }
            }

        }
    }

    private void paseoComido(int contadorPizzasCogidas) {
        if(contadorPizzasCogidas > 0){
            System.out.println("Cliente " + id + " se va a dar un paseo.");
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(20 * 1000, 31 * 1000));
                System.out.println("Paseo del cliente " + id + " terminado");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void paseoSinComer(int contadorPizzasCogidas) {
        if(contadorPizzasCogidas == 0){
            System.out.println("Cliente " + id + " se va a dar un paseo.");
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(10 * 1000, 16 * 1000));
                System.out.println("Paseo del cliente " + id + " terminado");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


}
