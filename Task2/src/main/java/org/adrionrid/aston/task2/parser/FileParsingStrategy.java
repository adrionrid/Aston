package org.adrionrid.aston.task2.parser;

import java.io.IOException;

import org.adrionrid.aston.task2.common.ParsingResult;
import org.adrionrid.aston.task2.model.Student;

public interface FileParsingStrategy {
    ParsingResult<Student> parse(String fileName) throws IOException;
}
