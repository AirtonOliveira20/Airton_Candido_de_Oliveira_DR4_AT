package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Invoice processarNotaFiscal = new Invoice("Airton", "airton@gmail.com", 2000, 1);

        processarNotaFiscal.processarNota();

    }
}
