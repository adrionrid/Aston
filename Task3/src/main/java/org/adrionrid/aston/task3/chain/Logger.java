package org.adrionrid.aston.task3.chain;

public abstract class Logger {
    protected Logger next;

    public final void setNext(final Logger next) { 
        this.next = next; 
    }

    public final void log(int level, String msg) {
        if (canHandle(level)) { 
            write(msg); 
        } else if (next != null) { 
            next.log(level, msg); 
        }
    }

    protected abstract boolean canHandle(int level);
    protected abstract void write(String msg);
}
