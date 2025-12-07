package cityMT;

import cityMT.city.City;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Simulator {
    private ExecutorService pool;
    private City city;

    public void start() {
        // Get the available threads of the machine
        int nThread = Runtime.getRuntime().availableProcessors() * 2;

        // Give the threads available to the pool
        pool = Executors.newFixedThreadPool(nThread);

        city = new City("First City");

        System.out.println("cai");

    }

    public void stop() {
        pool.close();
    }
}
