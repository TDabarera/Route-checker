package io;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvLoader {
    public static int printCsvHeaderAndCount (Path csvFilePath) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(csvFilePath)) {
            String headerLine = br.readLine();
            if (headerLine != null) {
                System.out.println("CSV Header: " + headerLine);
            } else {
                System.out.println("CSV file is empty.");
            }

            long lineCount = br.lines().count();
            System.out.println("Number of data lines: " + lineCount);
            return (int) lineCount;
        }
    }
}
