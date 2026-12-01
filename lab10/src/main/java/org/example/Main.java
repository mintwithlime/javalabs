package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        if (args.length < 1) {
            System.err.println("Please provide a file name");
            System.exit(1);
        }

        Parser parser = new Parser();
        List<Double> numbers = new ArrayList<>();
        double sum = 0;
        double average = 0;

        try (BufferedReader reader = Files.newBufferedReader(Path.of(args[0]))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                String record = line.trim();

                if (record.isEmpty()) {
                    continue;
                }

                try {
                    numbers.add(parser.parseRecord(record, lineNumber));
                } catch (NumberDataException err) {
                    System.err.println(err.getMessage());
                }
            }


        } catch (NoSuchFileException err) {
            System.err.println("No such file or directory: " + err.getMessage());
            System.exit(1);
        } catch (IOException err) {
            System.err.println("Error reading file: " + err.getMessage());
            System.exit(1);
        } catch (OutOfMemoryError err) {
            System.err.println("Out of memory: " + err.getMessage());
            System.exit(1);
        }

        for (double number : numbers) {
            sum += number;
        }

        if (!numbers.isEmpty()) {
            average = sum / numbers.size();
            System.out.printf("Amount of valid numbers: %d\n", numbers.size());
            System.out.println("Valid numbers: " + numbers);
            System.out.printf("Sum of valid numbers: %f\n", sum);
            System.out.printf("Average value: %f\n", average);
        } else {
            System.out.println("No valid numbers found");
        }
    }
}