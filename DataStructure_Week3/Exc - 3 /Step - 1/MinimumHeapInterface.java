public interface MinHeapInterface<E extends Comparable<? super E>> {

    /** Adds a new element to the heap */
    void add(E newItem);

    /** Removes and returns the minimum element */
    E removeMin();

    /** Retrieves the minimum element without removing it */
    E getMin();

    /** Checks if the heap is empty */
    boolean isEmpty();

    /** Returns the number of elements in the heap */
    int getSize();

    /** Clears all elements from the heap */
    void clear();
}
