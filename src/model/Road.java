package model;

public class Road {
    private final int roadId;
    private final int stopA;
    private final int stopB;
    private final int routeNo;
    private final double timeMin;
    private final double fareRs;

    public Road(int roadId, int stopA, int stopB, int routeNo, double timeMin, double fareRs) {
        this.roadId = roadId;
        this.stopA = stopA;
        this.stopB = stopB;
        this.routeNo = routeNo;
        this.timeMin = timeMin;
        this.fareRs = fareRs;
    }

    public int getRoadId() {
        return roadId;
    }

    public int getStopA() {
        return stopA;
    }

    public int getStopB() {
        return stopB;
    }

    public int getRouteNo() {
        return routeNo;
    }

    public double getTimeMin() {
        return timeMin;
    }

    public double getFareRs() {
        return fareRs;
    }

    @Override
    public String toString() {
    return "Road{roadId=" + roadId + ", stopA=" + stopA + ", stopB=" + stopB + ", routeNo=" + routeNo + ", timeMin=" + timeMin + ", fareRs=" + fareRs + "}";
}
}
