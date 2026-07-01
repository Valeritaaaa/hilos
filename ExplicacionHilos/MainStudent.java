package ExplicacionHilos;
public class MainStudent {
    public static void main(String[] args) {
        Student student1 = new Student("Vale", 4);
        Student student2 = new Student("Geo", 4);
        Student student3 = new Student("Kei", 4);
        
        student1.start();
        student2.start();
        student3.start();

        System.out.println("Tareas iniciales");
    }
}
