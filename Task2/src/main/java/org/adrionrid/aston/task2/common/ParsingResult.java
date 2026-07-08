package org.adrionrid.aston.task2.common;

import java.util.List;

public final class ParsingResult<T> {
    private final List<T> data;
    private final List<String> errors;

    public ParsingResult(List<T> data, List<String> errors) {
        this.data = List.copyOf(data);
        this.errors = List.copyOf(errors);
    }

    public List<T> getData() { 
        return data; 
    }

    public List<String> getErrors() { 
        return errors; 
    }
    
    public boolean hasErrors() { 
        return !errors.isEmpty(); 
    }

    public boolean isSuccess() { 
        return errors.isEmpty(); 
    }
}
