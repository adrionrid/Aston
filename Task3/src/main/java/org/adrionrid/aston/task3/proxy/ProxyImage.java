package org.adrionrid.aston.task3.proxy;

import java.util.Objects;

public final class ProxyImage implements Image {
    private RealImage realImage;
    
    @Override
    public void display() {
        if (realImage == null) { 
            this.realImage = new RealImage(); 
        }
        System.out.println("[Proxy]: Логирование времени доступа к картинке...");
        realImage.display();
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ProxyImage that = (ProxyImage) o;
        return Objects.equals(realImage, that.realImage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(realImage);
    }
}
