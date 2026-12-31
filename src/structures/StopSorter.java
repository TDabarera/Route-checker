package structures;

public class StopSorter {
    public static int[] sortReachableStops(Dijkstra.Result result) {
        int count = 0;
        for (int stopId = 1; stopId <= result.getNumStops(); stopId++) {
            if (result.isReachable(stopId)) {
                count++;
            }
        }

        int[] stopIds = new int[count];
        int index = 0;
        for (int stopId = 1; stopId <= result.getNumStops(); stopId++) {
            if (result.isReachable(stopId)) {
                stopIds[index] = stopId;
                index++;
            }
        }

        int[] temporary = new int[count];
        mergeSort(stopIds, temporary, 0, count - 1, result);
        return stopIds;
    }

    private static void mergeSort(int[] stopIds, int[] temporary, int left, int right,
            Dijkstra.Result result) {
        if (left >= right) {
            return;
        }

        int middle = (left + right) / 2;
        mergeSort(stopIds, temporary, left, middle, result);
        mergeSort(stopIds, temporary, middle + 1, right, result);
        merge(stopIds, temporary, left, middle, right, result);
    }

    private static void merge(int[] stopIds, int[] temporary, int left, int middle, int right,
            Dijkstra.Result result) {
        int first = left;
        int second = middle + 1;
        int output = left;

        while (first <= middle && second <= right) {
            if (result.getCostTo(stopIds[first]) <= result.getCostTo(stopIds[second])) {
                temporary[output] = stopIds[first];
                first++;
            } else {
                temporary[output] = stopIds[second];
                second++;
            }
            output++;
        }

        while (first <= middle) {
            temporary[output] = stopIds[first];
            first++;
            output++;
        }
        while (second <= right) {
            temporary[output] = stopIds[second];
            second++;
            output++;
        }
        for (int i = left; i <= right; i++) {
            stopIds[i] = temporary[i];
        }
    }
}
