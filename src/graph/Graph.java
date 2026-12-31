package graph;

import java.util.ArrayList;
import java.util.List;
import model.Stop;
import model.Road;
import rules.NetworkRules;

public class Graph {
    private final List<List<Edge>> adj; // adj = adjacency list

    public Graph (List<Stop> stops) {
        int maxId = 0;
        for (Stop stop : stops) {
            if (stop.getStopId() > maxId) {
                maxId = stop.getStopId();
            }
        }

        adj = new ArrayList<>(maxId + 1);
        for (int i = 0; i <= maxId; i++) {
            adj.add(new ArrayList<>());
        }
    }

   public void addUndirectedRoad(int fromId, int toId, int roadId, double weight) {

    // Direction 1: Stop 1 -> Stop 17
    adj.get(fromId).add(new Edge(toId, roadId, weight));

    // Direction 2: Stop 17 -> Stop 1
    adj.get(toId).add(new Edge(fromId, roadId, weight));
    }

    public void buildFromRoads(List<Road> roads, NetworkRules rules) {
        if (roads == null || rules == null) {
            return;
        }

        for (Road road : roads) {
            int roadId = road.getRoadId();

            if (rules.isRoadClosed(roadId)) {
                continue;
            }

            int baseTime = (int) road.getTimeMin();
            double weight = rules.getCongestionDelay(roadId, baseTime);

            addUndirectedRoad(road.getStopA(), road.getStopB(), roadId, weight);
        }
    }
}
