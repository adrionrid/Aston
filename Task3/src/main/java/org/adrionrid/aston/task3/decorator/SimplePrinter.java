package org.adrionrid.aston.task3.decorator;

import java.util.Objects;

public final class SimplePrinter implements Printer {
    @Override
    public void print() { 
        System.out.print("Привет, Мир!"); 
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        return o != null && getClass() == o.getClass();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass());
    }
}
