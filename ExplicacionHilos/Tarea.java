package ExplicacionHilos;
public class Tarea implements Runnable  {

    @Override
    public void run() {
        System.out.println("Runnable realiza una tarea");
    }
    
}
