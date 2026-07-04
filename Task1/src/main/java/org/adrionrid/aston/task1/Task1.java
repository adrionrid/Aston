package org.adrionrid.aston.task1;

import org.adrionrid.aston.task1.model.Car;
import org.adrionrid.aston.task1.model.Engine;

public class Task1 {
    public static void main(String[] args) {
        var horsepower = 200;
        var engine = new Engine(horsepower);
        var car = new Car(engine);
        
        System.out.println(car);
    }
}
