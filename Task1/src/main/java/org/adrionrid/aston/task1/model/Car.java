package org.adrionrid.aston.task1.model;

public final class Car {
    private final Engine engine; 

    public Car(Engine engine) {
        this.engine = new Engine(engine);
    }

    public Engine getEngine() {
        return new Engine(this.engine);
    }

    @Override
    public String toString() {
        return "Car{" + "engine=" + engine + '}';
    }
}
