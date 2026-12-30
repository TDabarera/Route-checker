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
                System.out.println("CSV Header: " + headerLine + " for file: " + csvFilePath.getFileName());
            } else {
                System.out.println("CSV file is empty.");
            }

            long lineCount = br.lines().count();
            System.out.println("Number of data lines: " + lineCount);
            return (int) lineCount;
        }
    }

    //----------Pass CSV file path to this method to load the CSV data into memory for further processing------------//
    public static String[][] loadCsvToMemory (Path csvFilePath, int rowCount) throws IOException {
        
        String[][] rows = new String[rowCount][];

        try (BufferedReader br = Files.newBufferedReader(csvFilePath)) {
           String headerLine = br.readLine(); 
           if (headerLine == null) {
            return new String[0][0]; // Return an empty array if the file is empty
           } else {

            int i = 0;
            String line;

            while ( i < rowCount && (line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue; // Skip blank lines
                }

                String[] cols = line.split(",", -1);
                for (int c = 0; c < cols.length; c++) {
                    cols[c] = cols[c].trim(); // Trim whitespace from each column
                }
                rows [i] = cols;
                i++;
            }

            //----------Trim the rows array if fewer lines were read than expected from rowCount----------------//
            if (i < rowCount) {
            String[][] trimmed = new String[i][];
            System.arraycopy(rows, 0, trimmed, 0, i);
            return trimmed;
           }

        }
        return rows;
    }
    }
}
