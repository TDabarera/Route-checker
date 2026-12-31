package structures;

public class StopHashTable {

    private static class Entry {
        final String key; // stop name
        int value;        // stop id
        Entry next;       // next item in the same bucket (chaining)

        Entry(String key, int value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry[] buckets;
    private int size;

    public StopHashTable(int initialCapacity) {
        int cap = Math.max(8, initialCapacity);
        this.buckets = new Entry[cap];
        this.size = 0;
    }

    private String normalize(String stopName) {
        return stopName.trim().toLowerCase();
    }

    private int hashIndex(String normalizedKey) {
        int h = 0;
        for (int i = 0; i < normalizedKey.length(); i++) {
            h = 31 * h + normalizedKey.charAt(i);
        }
        return (h & 0x7fffffff) % buckets.length;
    }

    public void put(String stopName, int stopId) {
        if (stopName == null) {
            return;
        }
        if ((double) (size + 1) / buckets.length > 0.75) {
            resize();
        }

        String key = normalize(stopName);
        int idx = hashIndex(key);
        Entry current = buckets[idx];

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = stopId;
                return;
            }
            current = current.next;
        }

        buckets[idx] = new Entry(key, stopId, buckets[idx]);
        size++;
    }

    public Integer get(String stopName) {
        if (stopName == null) {
            return null;
        }
        String key = normalize(stopName);
        int idx = hashIndex(key);
        Entry current = buckets[idx];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(String stopName) {
        return get(stopName) != null;
    }

    private void resize() {
        Entry[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        size = 0;

        for (Entry head : oldBuckets) {
            Entry current = head;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }

    public int size() {
        return size;
    }
}