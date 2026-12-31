package util;

import java.util.List;
import model.Road;
import model.Stop;
import rules.NetworkRules;

public class Helper {
    
    public static String getSummary(List<Stop> stops, List<Road> roads) {
        StringBuilder summary = new StringBuilder();

        summary.append("Stops:\n");
        if (stops == null) {
            summary.append("  No stops data provided.\n");
        } else if (stops.isEmpty()) {
            summary.append("  No stops loaded.\n");
        } else {
            for (Stop stop : stops) {
                summary.append("  ").append(stop).append("\n");
            }
        }

        summary.append("\nRoads:\n");
        if (roads == null) {
            summary.append("  No roads data provided.\n");
        } else if (roads.isEmpty()) {
            summary.append("  No roads loaded.\n");
        } else {
            for (Road road : roads) {
                summary.append("  ").append(road).append("\n");
            }
        }

        return summary.toString();
    }

    public static String getRulesSummary(List<Stop> stops, List<Road> roads) {
        NetworkRules rules = new NetworkRules();
        StringBuilder out = new StringBuilder();

        out.append("Home stop: ").append(rules.getHomeStop()).append("\n\n");

        out.append("Stops:\n");
        if (stops == null) {
            out.append("  No stops data provided.\n");
        } else {
            for (int i = 0; i < stops.size(); i++) {
                Stop stop = stops.get(i);

                String marker = "";
                if (stop.getStopId() == rules.getHomeStop()) {
                    marker = " (Home Stop)";
                }
                out.append("  ").append(stop).append(marker).append("\n");
            }
        }

        out.append("\nRoads:\n");
        if (roads == null) {
            out.append("  No roads data provided.\n");
        } else {
            for (int i = 0; i < roads.size(); i++) {
                Road road = roads.get(i);
                boolean closed = rules.isRoadClosed(road.getRoadId());
                boolean congested = rules.isRoadCongested(road.getRoadId());

                out.append("  ").append(road);
                if (closed) {
                    out.append(" (Closed");
                }
                if (congested) {
                    double adjustedTime = rules.getCongestionDelay(road.getRoadId(), road.getTimeMin());
                    out.append(closed ? ", " : " (")
                            .append("Congested: time ")
                            .append(road.getTimeMin())
                            .append(" -> ")
                            .append(adjustedTime)
                            .append(" minutes");
                }
                if (closed || congested) {
                    out.append(")");
                }
                out.append("\n");
            }
        }

        out.append("\nClosed roads:\n");
        if (roads == null) {
            out.append("  No roads data provided.\n");
        } else {
            boolean foundClosedRoad = false;
            for (int i = 0; i < roads.size(); i++) {
                Road road = roads.get(i);
                if (rules.isRoadClosed(road.getRoadId())) {
                    foundClosedRoad = true;
                    out.append("  ").append(road).append("\n");
                }
            }
            if (!foundClosedRoad) {
                out.append("  No closed roads.\n");
            }
        }

        out.append("\nCongested roads:\n");
        if (roads == null) {
            out.append("  No roads data provided.\n");
        } else {
            boolean foundCongestedRoad = false;
            for (int i = 0; i < roads.size(); i++) {
                Road road = roads.get(i);
                if (rules.isRoadCongested(road.getRoadId())) {
                    foundCongestedRoad = true;
                    double adjustedTime = rules.getCongestionDelay(road.getRoadId(), road.getTimeMin());
                    out.append("  ").append(road)
                            .append(" (time ")
                            .append(road.getTimeMin())
                            .append(" -> ")
                            .append(adjustedTime)
                            .append(" minutes)\n");
                }
            }
            if (!foundCongestedRoad) {
                out.append("  No congested roads.\n");
            }
        }
        return out.toString();
    }
    
}