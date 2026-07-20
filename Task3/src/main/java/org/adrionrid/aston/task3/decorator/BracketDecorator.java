package org.adrionrid.aston.task3.decorator;

import java.util.Objects;

public final class BracketDecorator implements Printer {
    private final Printer printer;

    public BracketDecorator(final Printer printer) { 
        this.printer = printer; 
    }
    
    @Override
    public void print() {
        System.out.print("[[[ ");
        printer.print();
        System.out.print(" ]]]");
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final BracketDecorator that = (BracketDecorator) o;
        return Objects.equals(printer, that.printer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(printer);
    }
}
