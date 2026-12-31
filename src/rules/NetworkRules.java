package rules;

public class NetworkRules {

/*
Closed roads: every road whose road ID ends in the same digit as R is closed.

Congested roads: every road whose road ID is divisible by (R mod 4) + 3 takes (R mod 5 + 1)
× 5 minutes longer.

Home stop: you start from stop number (R mod 50) + 1

Reg = 422510650
S number = s22010694
*/

    private static final int R = 50;

    public int getRegistrationValue() {
        return R;
    }

    public boolean isRoadClosed(int roadId) {
        return roadId % 10 == R % 10;
    }

    public boolean isRoadCongested(int roadId) {
        return roadId % ((R % 4) + 3) == 0;
    }

    public double getCongestionDelay(int roadId, double timeMin) {
        if (isRoadCongested(roadId)) {
            timeMin += (R % 5 + 1) * 5;
        }
        return timeMin;
    }

    public int getHomeStop() {
        return (R % 50) + 1;
    }
}
