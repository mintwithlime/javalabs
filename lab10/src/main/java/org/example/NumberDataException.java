package org.example;

public class NumberDataException extends Exception {
    private final int lineNumber;
    public NumberDataException(int lineNumber, String message) {
        super("Line " + lineNumber + ": " + message);
        this.lineNumber = lineNumber;
    }

    public NumberDataException(String message) {
        super(message);
        this.lineNumber = 0;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}
