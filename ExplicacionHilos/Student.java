package ExplicacionHilos;
public class Student extends Thread {
   private String name; 
   private int taskDuration;

   public Student(String name, int taskDuration) {
        this.taskDuration = taskDuration; 
        this.name = name; 
   }
   @Override
   public void run() {
        System.out.println("Inicio la tarea");
        //el try se utiliza para que funcione el sleep
        try {
            Thread.sleep(taskDuration * 1000);
        } catch (Exception e) {
            System.out.println("Fue interrumpido");
        }
        System.out.println("Tarea terminada " + name + " " + taskDuration);
   } 
   

}
