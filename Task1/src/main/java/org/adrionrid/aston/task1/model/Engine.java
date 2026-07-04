package org.adrionrid.aston.task1.model;

public class Engine {
    private int horsepower;

    public Engine(int horsepower) {
        this.horsepower = horsepower;
    }

    public Engine(Engine engine) {
        this.horsepower = engine.horsepower;
    }

    public int getHorsepower() {
        return this.horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    @Override
    public String toString() {
        return "Engine{" + "horsepower=" + horsepower + '}';
    }
}
