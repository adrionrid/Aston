package org.adrionrid.aston.task3.chain;

import java.util.Objects;

public final class EmailLogger extends Logger {
    @Override
    protected boolean canHandle(int level) { 
        return level == 2; 
    }

    @Override
    protected void write(String msg) { 
        System.out.println("[Email ALERT]: " + msg); 
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final EmailLogger that = (EmailLogger) o;
        return Objects.equals(next, that.next);
    }

    @Override
    public int hashCode() {
        return Objects.hash(next);
    }
}
