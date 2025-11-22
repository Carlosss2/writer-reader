package threards;
import pattern.ReaderWriter;

public class Writer extends Thread {

    private String name;
    private ReaderWriter readerWriter;

    public Writer(String name, ReaderWriter readerWriter) {
        this.name = name;
        this.readerWriter = readerWriter;
    }

    @Override
    public void run() {
        while (true) {
            readerWriter.write(name);
            // ceder después de escribir para dar oportunidad a lectores
            Thread.yield();
        }
    }
}