package threards;

import pattern.ReaderWriter;

public class Reader extends Thread {

    private String name;
    private ReaderWriter readerWriter;

    public Reader(String name, ReaderWriter readerWriter) {
        this.name = name;
        this.readerWriter = readerWriter;
    }

    @Override
    public void run() {
        while (true) {
            readerWriter.read(name);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}