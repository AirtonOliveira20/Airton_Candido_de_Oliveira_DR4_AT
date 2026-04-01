package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        CalcularPrecoDoProduto primeiroProduto = new CalcularPrecoDoProduto();

        System.out.println(primeiroProduto.calcularPrecoFinalDeProduto(100, 1, false));
    }
}
