package ExplicacionHilos;
public class Main{
    public static void main(String[] args) {
        //System.out.println(Thread.currentThread().getName());
        /*MiHilo hilo1 = new MiHilo(); 
        MiHilo hilo2 = new MiHilo(); 
        MiHilo hilo3 = new MiHilo();
        hilo1.start();
        hilo2.start();
        hilo3.start();
        System.out.println("Hilo terminado");*/

        //aquí ya se crea el hilo
        Tarea tarea = new Tarea(); 
        Thread thread = new Thread(tarea);
                System.out.println(thread.getState());
        thread.start();
        System.out.println(thread.getState());

        
    }
}
