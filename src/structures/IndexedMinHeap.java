package structures;

import java.util.Arrays;

public class IndexedMinHeap {

    private final int[] heap;  // heap[slot] = stop id
    private final int[] dist;  // dist[stop] = priority (cost so far)
    private final int[] pos;   // pos[stop] = slot in heap, or -1
    private int size;

    public IndexedMinHeap(int maxStops) {
        heap = new int[maxStops];
        dist = new int[maxStops];
        pos = new int[maxStops];
        Arrays.fill(pos, -1);
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(int stop) {
        return pos[stop] != -1;
    }

    public void insert(int stop, int priority) {
        dist[stop] = priority;
        heap[size] = stop;
        pos[stop] = size;
        size++;
        siftUp(size - 1);
    }

    public int extractMin() {
        int top = heap[0];
        size--;
        if (size > 0) {
            swap(0, size);      // move last item to the top
        }
        pos[top] = -1;          // top is no longer in the heap
        if (size > 0) {
            siftDown(0);
        }
        return top;
    }

    public void decreaseKey(int stop, int newPriority) {
        if (!contains(stop) || newPriority >= dist[stop]) {
            return;
        }
        dist[stop] = newPriority;
        siftUp(pos[stop]);
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (dist[heap[i]] >= dist[heap[parent]]) {
                break;
            }
            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && dist[heap[left]] < dist[heap[smallest]]) {
                smallest = left;
            }
            if (right < size && dist[heap[right]] < dist[heap[smallest]]) {
                smallest = right;
            }
            if (smallest == i) {
                break;
            }
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int i, int j) {
        int stopI = heap[i];
        int stopJ = heap[j];
        heap[i] = stopJ;
        heap[j] = stopI;
        pos[stopJ] = i;
        pos[stopI] = j;
    }
}