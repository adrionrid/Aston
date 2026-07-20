package org.adrionrid.aston.task3.strategy;

import java.util.Objects;

public final class Order {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(final PaymentStrategy strategy) { 
        this.strategy = strategy; 
    }

    public void processOrder(int amount) { 
        if (strategy != null) {
            strategy.pay(amount); 
        }
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final Order order = (Order) o;
        return Objects.equals(strategy, order.strategy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(strategy);
    }
}
