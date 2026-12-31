# Regional Bus Route Planner

This project reads stops from `data/stops.csv` and roads from `data/roads.csv`.
The registration value used by `NetworkRules` is 50.

## Compile and run

From the project folder in PowerShell:

```powershell
javac -d bin (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp bin App
```

The program prints the home stop, closed roads, and congestion-adjusted times.
Enter a destination stop name, then choose `1` for travel time or `2` for fare.
It prints the selected route, bus numbers, total cost, and reachable stops sorted
by that cost.

## Performance run

```powershell
java -cp bin structures.PerformanceTest
```

The output is CSV-formatted with results for 100, 1,000, 10,000, and 50,000
stops. Each generated graph includes a connected chain and additional random
roads. The reported time is the average of five Dijkstra runs after one warm-up
run; graph construction is not included in the timing.

One sample run is saved in [data/dijkstra-performance.csv](./data/dijkstra-performance.csv),
with its chart in [data/dijkstra-performance.svg](./data/dijkstra-performance.svg).
Timing values vary by machine, so rerun the benchmark before using results in a
performance comparison.
