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
            throw new IllegalArgumentException("Heap içine null eleman eklenemez.");
        }
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size] = item;
        siftUp(size);
        size++;
    }

    public T removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap boş, en küçük eleman çıkarılamaz.");
        }
        T minItem = (T) elements[0];
        size--;
        elements[0] = elements[size];
        elements[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return minItem;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap boş, en küçük eleman okunamaz.");
        }
        return (T) elements[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void siftUp(int index) {
        int currentIndex = index;
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            T currentItem = (T) elements[currentIndex];
            T parentItem = (T) elements[parentIndex];
            if (currentItem.compareTo(parentItem) < 0) {
                swap(currentIndex, parentIndex);
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int currentIndex = index;
        while (true) {
            int leftChild = 2 * currentIndex + 1;
            int rightChild = 2 * currentIndex + 2;
            int smallestIndex = currentIndex;

            if (leftChild < size) {
                T leftItem = (T) elements[leftChild];
                T smallestItem = (T) elements[smallestIndex];
                if (leftItem.compareTo(smallestItem) < 0) {
                    smallestIndex = leftChild;
                }
            }

            if (rightChild < size) {
                T rightItem = (T) elements[rightChild];
                T smallestItem = (T) elements[smallestIndex];
                if (rightItem.compareTo(smallestItem) < 0) {
                    smallestIndex = rightChild;
                }
            }

            if (smallestIndex != currentIndex) {
                swap(currentIndex, smallestIndex);
                currentIndex = smallestIndex;
            } else {
                break;
            }
        }
    }

    private void swap(int firstIndex, int secondIndex) {
        Object temp = elements[firstIndex];
        elements[firstIndex] = elements[secondIndex];
        elements[secondIndex] = temp;
    }
}
