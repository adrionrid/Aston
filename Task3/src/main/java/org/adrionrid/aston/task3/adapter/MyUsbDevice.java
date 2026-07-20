package org.adrionrid.aston.task3.adapter;

import java.util.Objects;

public final class MyUsbDevice implements USB {
    @Override
    public void connectUSB() { 
        System.out.println("Успешное соединение через старый USB-порт"); 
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
