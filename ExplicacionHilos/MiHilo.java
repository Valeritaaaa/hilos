package ExplicacionHilos;
public class MiHilo extends Thread{

    @Override
    public void run() {
        try {
           Thread.sleep(5000);
           System.out.println("Hilo terminado"); 
        } catch (Exception e) {
            System.out.println("Hilo terminado");
        }
    }
}
