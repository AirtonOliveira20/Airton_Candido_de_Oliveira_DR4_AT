package org.example;


public class App 
{
    public static void main( String[] args )
    {
        ClassificadorDeInteiros classificador = new ClassificadorDeInteiros();

        classificador.exibirClassificacaoDoInteiro(11);
        classificador.exibirClassificacaoDoInteiro(3);
        classificador.exibirClassificacaoDoInteiro(-9999);
        classificador.exibirClassificacaoDoInteiro(6);

    }
}
