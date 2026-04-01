package org.example;

import javax.print.Doc;

public class HtmlDocument extends Document {
    @Override
    public void print() {
        System.out.println("Printing HTML");
    }
}
