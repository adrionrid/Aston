package org.adrionrid.aston.task3.proxy;

import java.util.Objects;

public final class RealImage implements Image {
    public RealImage() { 
        System.out.println("-> Тяжелая загрузка картинки с диска..."); 
    }

    @Override
    public void display() { 
        System.out.println("Отображение картинки на экране"); 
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
