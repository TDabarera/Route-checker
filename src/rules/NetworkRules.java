package rules;

public class NetworkRules {

/*
Closed roads: every road whose road ID ends in the same digit as R is closed.

Congested roads: every road whose road ID is divisible by (R mod 4) + 3 takes (R mod5+1)
× 5 minutes longer.

Home stop: you start from stop number (R mod 50) + 1

Reg = 422510650
S number = s22010694
*/

int r = 50;

public boolean isRoadClosed(int roadId) {
    return roadId % 10 == r % 10;
}

public boolean isRoadCongested(int roadId) {
    return roadId % ((r % 4) + 3) == 0;
}

public double getCongestionDelay(int roadId, int timeMin) {
    if (isRoadCongested(roadId)) {
       timeMin += (r % 5 + 1) * 5;
    }
    return timeMin;
}

public int getHomeStop() {
    return (r % 50) + 1;
}

}