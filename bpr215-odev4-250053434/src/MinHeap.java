import java.util.Arrays;
import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class MinHeap<T extends Comparable<T>> {
    private Object[] elements;
    private int size;

    public MinHeap() {
        this.elements = new Object[4];
        this.size = 0;
    }

    public void insert(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Heap'e null eleman eklenemez.");
        }
        if (this.size == this.elements.length) {
            this.elements = Arrays.copyOf(this.elements, this.elements.length * 2);
        }
        this.elements[this.size] = item;
        siftUp(this.size);
        this.size++;
    }

    public T removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        T minItem = (T) this.elements[0];
        this.size--;
        this.elements[0] = this.elements[this.size];
        this.elements[this.size] = null;
        if (this.size > 0) {
            siftDown(0);
        }
        return minItem;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return (T) this.elements[0];
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    private void siftUp(int index) {
        int current = index;
        while (current > 0) {
            int parent = (current - 1) / 2;
            T currentItem = (T) this.elements[current];
            T parentItem = (T) this.elements[parent];
            if (currentItem.compareTo(parentItem) < 0) {
                swap(current, parent);
                current = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int current = index;
        while (true) {
            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int smallest = current;

            if (left < this.size) {
                T leftItem = (T) this.elements[left];
                T smallestItem = (T) this.elements[smallest];
                if (leftItem.compareTo(smallestItem) < 0) {
                    smallest = left;
                }
            }
            if (right < this.size) {
                T rightItem = (T) this.elements[right];
                T smallestItem = (T) this.elements[smallest];
                if (rightItem.compareTo(smallestItem) < 0) {
                    smallest = right;
                }
            }
            if (smallest != current) {
                swap(current, smallest);
                current = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int first, int second) {
        Object temp = this.elements[first];
        this.elements[first] = this.elements[second];
        this.elements[second] = temp;
    }
}
