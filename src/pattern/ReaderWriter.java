package pattern;

import models.Monitor;

public class ReaderWriter {

    private Monitor monitor;
    private int sharedData = 0;

    public ReaderWriter(Monitor monitor) {
        this.monitor = monitor;
    }

    public void read(String name) {
        try {
            monitor.startRead();
            System.out.println(name + " leyendo: " + sharedData);

            Thread.sleep(400);

            System.out.println(name + " terminó de leer");
            monitor.stopRead();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void write(String name) {
        try {
            monitor.startWrite();
            sharedData++;

            System.out.println(name + " escribiendo: " + sharedData);

            Thread.sleep(500);

            System.out.println(name + " terminó de escribir");
            monitor.stopWrite();

            Thread.sleep(150);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
