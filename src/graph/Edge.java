package graph;

public class Edge {
    private int toStopId;
    private int roadId;
    private double weight;

    public Edge(int toStopId, int roadId, double weight) {
        this.toStopId = toStopId;
        this.roadId = roadId;
        this.weight = weight;
    }

    public int getToStopId() {
        return toStopId;
    }

    public int getRoadId() {
        return roadId;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Edge{to=" + toStopId + ", roadId=" + roadId + ", weight=" + weight + "}";
    }
}
