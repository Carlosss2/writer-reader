package models;


public class Monitor {

    private int activeReaders = 0;
    private boolean activeWriter = false;

    // lector entra
    public synchronized void startRead() throws InterruptedException {
        while (activeWriter) {
            wait();
        }
        activeReaders++;
    }

    // lector sale
    public synchronized void stopRead() {
        activeReaders--;
        if (activeReaders == 0) {
            notifyAll();
        }
    }

    // escritor entra
    public synchronized void startWrite() throws InterruptedException {
        while (activeWriter || activeReaders > 0) {
            wait();
        }
        activeWriter = true;
    }

    // escritor sale
    public synchronized void stopWrite() {
        activeWriter = false;
        notifyAll();
    }
}