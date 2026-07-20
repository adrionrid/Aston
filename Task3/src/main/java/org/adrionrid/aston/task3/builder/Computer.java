package org.adrionrid.aston.task3.builder;

import java.util.Objects;

public final class Computer {
    private final String cpu;
    private final String ram;

    private Computer(final Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
    }

    public String getCpu() { 
        return cpu; 
    }

    public String getRam() { 
        return ram; 
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final Computer computer = (Computer) o;
        return Objects.equals(cpu, computer.cpu) && Objects.equals(ram, computer.ram);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpu, ram);
    }

    public static final class Builder {
        private String cpu;
        private String ram;
        
        public Builder setCpu(String cpu) { 
            this.cpu = cpu; 
            return this; 
        }

        public Builder setRam(String ram) { 
            this.ram = ram; 
            return this; 
        }

        public Computer build() { 
            return new Computer(this); 
        }
    }
}
