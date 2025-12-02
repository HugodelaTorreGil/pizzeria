package psp.unidad02.tarea203;

public class BandejaPizzas {

    public int numPizzas;

    public synchronized void depositarPizza(){
        numPizzas++;
    }

    public synchronized boolean tomarPizza(){
        if(numPizzas > 0){
            numPizzas--;
            return true;
        }
        return false;
    }

    public synchronized int getNumPizzas(){
        return numPizzas;
    }
}
