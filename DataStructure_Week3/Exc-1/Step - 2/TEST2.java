package Week3;

public class Test2 {
    public static void main(String[] args) {
        Integer[] E = {11, 22, 2, 16, 10, 20};
        
        MaxHeapInterface<Integer> maxHeap = new MaxHeap<>(Arrays.asList(E));
        for (int i = 0; i < A.length; i++) {
            maxHeap.add(E[i]);
        }
        if (maxHeap.isEmpty())
            System.out.println("The heap is empty - INCORRECT");
        else
            System.out.println("The heap is not empty; it contains " +
                    maxHeap.getSize() + " entries.");
        System.out.println("The largest entry is " + maxHeap.getMax());
        System.out.println("\n\nRemoving entries in descending order:");
        while (!maxHeap.isEmpty())
            System.out.println("Removing " + maxHeap.removeMax());
    }
}