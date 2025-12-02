package psp.unidad02.tarea203;

import java.sql.Time;
import java.util.List;
import java.util.Random;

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

        while(true){
            System.out.println("Pizzero " + id + " empieza a hacer una pizza.");

            int tiempo = creacionPizzas();
            dormir(tiempo);

            bandejaPizzas.depositarPizza();

            System.out.println("Pizzero " + id + " ha terminado una pizza y la ha depositado. Número de pizzas en bandeja: " + bandejaPizzas.getNumPizzas());
        }
    }

    private int creacionPizzas(){
        Random random = new Random();
        int tiempoCreacion = random.nextInt(5,10);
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
