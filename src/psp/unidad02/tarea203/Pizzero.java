package psp.unidad02.tarea203;

import java.util.concurrent.ThreadLocalRandom;

public class Pizzero implements Runnable{

    int id;
    BandejaPizzas bandejaPizzas;

    public Pizzero(int id, BandejaPizzas bandejaPizzas) {
        this.id = id;
        this.bandejaPizzas = bandejaPizzas;
    }

    @Override
    public void run() {
        System.out.println("Pizzero " + id + " iniciado.");

        while(bandejaPizzas.isAbierta()){
            System.out.println("Pizzero " + id + " empieza a hacer una pizza.");

            int tiempo = creacionPizzas();
            dormir(tiempo);

            bandejaPizzas.depositarPizza();

            System.out.println("Pizzero " + id + " ha terminado una pizza y la ha depositado. Número de pizzas en bandeja: " + bandejaPizzas.getNumPizzas());
        }

        System.out.println("El pizzero " + id + " ha terminado su jornada laboral, se va a casa con su familia");
    }

    private int creacionPizzas(){
        int tiempoCreacion = ThreadLocalRandom.current().nextInt(5,11);
        return tiempoCreacion;
    }

    private void dormir(int tiempo){
        try{
            Thread.sleep(tiempo * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
