import models.Monitor;
import pattern.ReaderWriter;
import threards.Reader;
import threards.Writer;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {
        System.out.print("Ingrese la cantidad de lectores: ");
        int numReaders = sc.nextInt();

        System.out.print("Ingrese la cantidad de Escritores: ");
        int numWrites = sc.nextInt();

        Monitor monitor = new Monitor();
        ReaderWriter rw = new ReaderWriter(monitor);

        for (int i = 1; i <= numReaders; i++) {
            Thread reader = new Thread(new Reader("Lector " + i, rw));
            reader.start();
        }

        for (int i = 1; i <= numWrites; i++) {
            Thread writer = new Thread(new Writer("Escritor " + i, rw));
            writer.start();
        }
    }
}