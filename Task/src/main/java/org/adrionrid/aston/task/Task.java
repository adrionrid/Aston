package org.adrionrid.aston.task;

public class Task {

    public static void main(String[] args) {
        var horsepower = 200;
        var engine = new Engine(horsepower);
        var car = new Car(engine);
        
        System.out.println(car);
    }
}
