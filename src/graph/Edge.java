package graph;

public class Edge {
    private final int toStopId;
    private final int roadId;
    private final int busNumber;
    private final double travelTime;
    private final double fare;
    private final boolean closed;

    public Edge(int toStopId, int roadId, int busNumber, double travelTime, double fare, boolean closed) {
        this.toStopId = toStopId;
        this.roadId = roadId;
        this.busNumber = busNumber;
        this.travelTime = travelTime;
        this.fare = fare;
        this.closed = closed;
    }

    public int getToStopId() {
        return toStopId;
    }

    public int getRoadId() {
        return roadId;
    }

    public int getBusNumber() {
        return busNumber;
    }

    public double getTravelTime() {
        return travelTime;
    }

    public double getFare() {
        return fare;
    }

    public boolean isClosed() {
        return closed;
    }

    public double getCost(int costType) {
        if (costType == 1) {
            return travelTime;
        }
        if (costType == 2) {
            return fare;
        }
        throw new IllegalArgumentException("Cost type must be travel time or fare");
    }
}
