import java.util.Arrays;

/**
 * Generic MinHeap implementation using an array.
 */
public class MyMinHeap<E extends Comparable<? super E>> implements MinHeapInterface<E> {

    private E[] heapData;       // Ignore index 0
    private int lastIndex;       // Last element index
    private boolean initialized;
    private static final int DEFAULT_CAPACITY = 25;

    public MyMinHeap() {
        this(DEFAULT_CAPACITY);
    }

    public MyMinHeap(int capacity) {
        @SuppressWarnings("unchecked")
        E[] tempArray = (E[]) new Comparable[capacity + 1];
        heapData = tempArray;
        lastIndex = 0;
        initialized = true;
    }

    @Override
    public void add(E newItem) {
        checkInitialization();
        int newPos = lastIndex + 1;
        int parentPos = newPos / 2;

        while (parentPos > 0 && newItem.compareTo(heapData[parentPos]) < 0) {
            heapData[newPos] = heapData[parentPos];
            newPos = parentPos;
            parentPos = newPos / 2;
        }

        heapData[newPos] = newItem;
        lastIndex++;
        ensureCapacity();
    }

    @Override
    public E removeMin() {
        checkInitialization();
        if (isEmpty()) {
            return null;
        } else {
            E minItem = heapData[1];
            heapData[1] = heapData[lastIndex];
            lastIndex--;
            siftDown(1);
            return minItem;
        }
    }

    private void siftDown(int rootPos) {
        E temp = heapData[rootPos];
        int leftChild = 2 * rootPos;
        boolean done = false;

        while (!done && leftChild <= lastIndex) {
            int smallerChild = leftChild;
            int rightChild = leftChild + 1;

            if (rightChild <= lastIndex && heapData[rightChild].compareTo(heapData[leftChild]) < 0) {
                smallerChild = rightChild;
            }

            if (temp.compareTo(heapData[smallerChild]) > 0) {
                heapData[rootPos] = heapData[smallerChild];
                rootPos = smallerChild;
                leftChild = 2 * rootPos;
            } else {
                done = true;
            }
        }

        heapData[rootPos] = temp;
    }

    @Override
    public E getMin() {
        checkInitialization();
        return isEmpty() ? null : heapData[1];
    }

    @Override
    public boolean isEmpty() {
        return lastIndex < 1;
    }

    @Override
    public int getSize() {
        return lastIndex;
    }

    @Override
    public void clear() {
        for (int i = lastIndex; i > 0; i--) {
            heapData[i] = null;
        }
        lastIndex = 0;
    }

    private void ensureCapacity() {
        if (lastIndex >= heapData.length - 1) {
            heapData = Arrays.copyOf(heapData, heapData.length * 2);
        }
    }

    private void checkInitialization() {
        if (!initialized) {
            throw new SecurityException("MinHeap object is not initialized properly.");
        }
    }
}
