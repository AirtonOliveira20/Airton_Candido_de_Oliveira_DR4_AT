package org.example;


public class App 
{
    public static void main( String[] args )
    {
        HtmlDocument imprimirDocumentoEmHTML = new HtmlDocument();

        imprimirDocumentoEmHTML.print();

        PdfDocument imprimirDocumentoEmPDF = new PdfDocument();

        imprimirDocumentoEmPDF.print();

        TextDocument imprimirDocumentoEmText = new TextDocument();

        imprimirDocumentoEmText.print();

    }
}
