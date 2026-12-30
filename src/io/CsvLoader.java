package io;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Stop;
import model.Road;

public class CsvLoader {
    public static List<Stop> loadStops (Path filePath) throws IOException {
        List<Stop> stops = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
           String headerLine = br.readLine(); // Read the header line
           if (headerLine == null) {
               return stops; // Return empty list if file is empty
           }

           String line;
              while ((line = br.readLine()) != null) {
                String[] values = line.split(","); // Assuming CSV is comma-separated
                     int stopId = Integer.parseInt(values[0].trim());
                     String stopName = values[1].trim();
                     String district = values[2].trim();
                     
                     stops.add(new Stop(stopId, stopName, district));
                }
              }
        return stops;
    }

     public static List<Road> loadRoads (Path filePath) throws IOException {
        List<Road> roads = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
           String headerLine = br.readLine(); // Read the header line
           if (headerLine == null) {
               return roads; // Return empty list if file is empty
           }

           String line;
              while ((line = br.readLine()) != null) {
                String[] values = line.split(","); 
                     int roadId = Integer.parseInt(values[0].trim());
                     int stopA = Integer.parseInt(values[1].trim());
                     int stopB = Integer.parseInt(values[2].trim());
                     int routeNo = Integer.parseInt(values[3].trim());
                     double timeMin = Double.parseDouble(values[4].trim());
                     double fareRs = Double.parseDouble(values[5].trim());
                     
                     roads.add(new Road(roadId, stopA, stopB, routeNo, timeMin, fareRs));
                }
              }
        return roads;
        
    }
}
