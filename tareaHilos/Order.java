package tareaHilos;

import java.time.LocalTime;

public class Order implements Runnable{
    private int numOrder; 

    public Order(int numOrder) {
        this.numOrder = numOrder;
    }

    @Override
    public void run() {
        String nameHilo = Thread.currentThread().getName();

        String inicio =
        "\n-------------------------" +
        "\nPedido # " + numOrder +
        "\nIniciado por: " + nameHilo +
        "\nHora de inicio: " + LocalTime.now();
        System.out.println(inicio);

        try{
            Thread.sleep(2000); 
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        
        String fin =
        "Hora de finalizacion: " + LocalTime.now() +
        "\nPedido # " + numOrder + " finalizado";

        System.out.println(fin);
    } 
}
