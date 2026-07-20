package org.adrionrid.aston.task3.strategy;

import java.util.Objects;

public final class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) { 
        System.out.println("Оплачено " + amount + " руб. через Credit Card"); 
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
