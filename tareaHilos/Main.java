package tareaHilos;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            Order order = new Order(i);
            executor.execute(order);
        }
        executor.shutdown();
    }
}
