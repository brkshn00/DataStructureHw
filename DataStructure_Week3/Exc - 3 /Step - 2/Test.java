public class TestMinHeap {
    public static void main(String[] args) {
        Integer[] E = {11, 22, 2, 16, 10, 20};

        MinHeapInterface<Integer> minHeap = new MyMinHeap<>();

        for (int i = 0; i < E.length; i++) {
            minHeap.add(E[i]);
        }

        if (minHeap.isEmpty())
            System.out.println("The heap is empty - INCORRECT");
        else
            System.out.println("The heap is not empty; it contains " +
                    minHeap.getSize() + " entries.");

        System.out.println("The smallest entry is " + minHeap.getMin());

        System.out.println("\nRemoving entries in ascending order:");
        while (!minHeap.isEmpty())
            System.out.println("Removing " + minHeap.removeMin());
    }
}
