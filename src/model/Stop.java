package model;

public class Stop {
    private final int stopId;
    private final String stopName;
    private final String district;

    public Stop(int stopId, String stopName, String district) {
        this.stopId = stopId;
        this.stopName = stopName;
        this.district = district;
    }

    public int getStopId() {
        return stopId;
    }

    public String getStopName() {
        return stopName;
    }

    public String getDistrict() {
        return district;
    }

    @Override
    public String toString() {
    return "Stop{id=" + stopId + ", name='" + stopName + "', district='" + district + "'}";
}
}
