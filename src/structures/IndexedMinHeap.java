package structures;

public class IndexedMinHeap {
    private final int[] heap;
    private final double[] priority;
    private final int[] position;
    private int size;

    public IndexedMinHeap(int maxStops) {
        if (maxStops < 0) {
            throw new IllegalArgumentException("Number of stops cannot be negative");
        }

        heap = new int[maxStops];
        priority = new double[maxStops + 1];
        position = new int[maxStops + 1];
        for (int stopId = 0; stopId <= maxStops; stopId++) {
            position[stopId] = -1;
        }
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(int stopId) {
        return stopId >= 1 && stopId < position.length && position[stopId] != -1;
    }

    public void insert(int stopId, double newPriority) {
        checkStopId(stopId);
        if (size >= heap.length) {
            throw new IllegalStateException("Heap is full");
        }
        if (contains(stopId)) {
            throw new IllegalArgumentException("Stop is already in the heap");
        }

        priority[stopId] = newPriority;
        heap[size] = stopId;
        position[stopId] = size;
        size++;
        siftUp(size - 1);
    }

    public int extractMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot extract from an empty heap");
        }

        int smallestStop = heap[0];
        size--;
        if (size > 0) {
            swap(0, size);
        }
        position[smallestStop] = -1;
        if (size > 0) {
            siftDown(0);
        }
        return smallestStop;
    }

    public void decreaseKey(int stopId, double newPriority) {
        checkStopId(stopId);
        if (!contains(stopId)) {
            throw new IllegalArgumentException("Stop is not in the heap");
        }
        if (newPriority > priority[stopId]) {
            throw new IllegalArgumentException("New priority must not be larger");
        }
        if (newPriority == priority[stopId]) {
            return;
        }

        priority[stopId] = newPriority;
        siftUp(position[stopId]);
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (priority[heap[index]] >= priority[heap[parent]]) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && priority[heap[left]] < priority[heap[smallest]]) {
                smallest = left;
            }
            if (right < size && priority[heap[right]] < priority[heap[smallest]]) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int first, int second) {
        int firstStop = heap[first];
        int secondStop = heap[second];
        heap[first] = secondStop;
        heap[second] = firstStop;
        position[firstStop] = second;
        position[secondStop] = first;
    }

    private void checkStopId(int stopId) {
        if (stopId < 1 || stopId >= position.length) {
            throw new IllegalArgumentException("Stop id is outside the heap range");
        }
    }
}
