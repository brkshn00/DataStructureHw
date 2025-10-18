import java.util.Arrays;
import java.util.Collection;

/**
 * Generic MaxHeap implementation using an array.
 * 
 * @author Adapted
 * @version 1.0
 */
public final class MyMaxHeap<E extends Comparable<? super E>> implements MaxHeapInterface<E> {
    
    private E[] heapArray;          // Ignore index 0
    private int lastPos;             // Last element index
    private boolean isInitialized = false;
    private static final int DEFAULT_SIZE = 5;
    private static final int MAX_SIZE = 10000;

    public MyMaxHeap() {
        this(DEFAULT_SIZE);
    }

    public MyMaxHeap(int initialSize) {
        isInitialized = false;
        checkCapacity(initialSize);
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Comparable[initialSize + 1];
        heapArray = temp;
        lastPos = 0;
        isInitialized = true;
    }

    public MyMaxHeap(E[] items) {
        this(items.length);
        lastPos = items.length;
        for (int i = 0; i < items.length; i++) {
            heapArray[i + 1] = items[i];
        }
        for (int root = lastPos / 2; root > 0; root--) {
            siftDown(root);
        }
    }

    public MyMaxHeap(Collection<? extends E> items) {
        this(items.size());
        lastPos = items.size();
        int index = 1;
        for (E item : items) {
            heapArray[index++] = item;
        }
        for (int root = lastPos / 2; root > 0; root--) {
            siftDown(root);
        }
    }

    @Override
    public void add(E newItem) {
        checkIntegrity();
        int newIndex = lastPos + 1;
        int parentIndex = newIndex / 2;

        while (parentIndex > 0 && newItem.compareTo(heapArray[parentIndex]) > 0) {
            heapArray[newIndex] = heapArray[parentIndex];
            newIndex = parentIndex;
            parentIndex = newIndex / 2;
        }

        heapArray[newIndex] = newItem;
        lastPos++;
        ensureCapacity();
    }

    @Override
    public E removeMax() {
        checkIntegrity();
        E top = null;
        if (!isEmpty()) {
            top = heapArray[1];
            heapArray[1] = heapArray[lastPos];
            lastPos--;
            siftDown(1);
        }
        return top;
    }

    @Override
    public E getMax() {
        checkIntegrity();
        return isEmpty() ? null : heapArray[1];
    }

    @Override
    public boolean isEmpty() {
        return lastPos < 1;
    }

    @Override
    public int getSize() {
        return lastPos;
    }

    @Override
    public void clear() {
        checkIntegrity();
        for (int i = lastPos; i > 0; i--) {
            heapArray[i] = null;
        }
        lastPos = 0;
    }

    private void siftDown(int root) {
        E temp = heapArray[root];
        int left = 2 * root;
        boolean done = false;

        while (!done && left <= lastPos) {
            int largerChild = left;
            int right = left + 1;

            if (right <= lastPos && heapArray[right].compareTo(heapArray[largerChild]) > 0) {
                largerChild = right;
            }

            if (temp.compareTo(heapArray[largerChild]) < 0) {
                heapArray[root] = heapArray[largerChild];
                root = largerChild;
                left = 2 * root;
            } else {
                done = true;
            }
        }

        heapArray[root] = temp;
    }

    private void ensureCapacity() {
        int capacity = heapArray.length - 1;
        if (lastPos >= capacity) {
            int newCapacity = 2 * capacity;
            checkCapacity(newCapacity);
            heapArray = Arrays.copyOf(heapArray, newCapacity + 1);
        }
    }

    private void checkIntegrity() {
        if (!isInitialized) {
            throw new SecurityException("Heap object not initialized properly.");
        }
    }

    private void checkCapacity(int size) {
        if (size < DEFAULT_SIZE) {
            throw new IllegalStateException("Heap size smaller than minimum: " + DEFAULT_SIZE);
        } else if (size > MAX_SIZE) {
            throw new IllegalStateException("Heap size exceeds maximum: " + MAX_SIZE);
        }
    }
}
