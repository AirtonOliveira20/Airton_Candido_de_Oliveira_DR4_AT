package org.example;

import javax.print.Doc;

public class PdfDocument extends Document {
    @Override
    public void print() {
        System.out.println("Printing PDF");
    }
}
