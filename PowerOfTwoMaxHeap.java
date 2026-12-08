import java.util.ArrayList;
import java.util.NoSuchElementException;

public class PowerOfTwoMaxHeap {

    private final ArrayList<Integer> heap;
    private final long childrenPerNode;

    public PowerOfTwoMaxHeap(int exponent) {

        if (exponent < 0) {
            throw new IllegalArgumentException(
                "Exponent cannot be negative"
            );
        }

        heap = new ArrayList<>();

        // Prevent overflow for extremely large exponents.
        childrenPerNode = exponent >= 63
                ? Long.MAX_VALUE
                : 1L << exponent;
    }

    // Insert a new value into the Max Heap
    public void insert(int value) {

        heap.add(value);

        int index = heap.size() - 1;

        while (index > 0) {

            int parentIndex =
                (int) ((index - 1L) / childrenPerNode);

            if (heap.get(index) > heap.get(parentIndex)) {

                swap(index, parentIndex);
                index = parentIndex;

            } else {
                break;
            }
        }
    }

    // Remove and return the maximum value
    public int popMax() {

        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int max = heap.get(0);

        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }

        return max;
    }

    // Restore Max Heap property by moving an element downward
    private void siftDown(int index) {

        int size = heap.size();

        while (size > 1) {

            // Check whether this node has any children.
            if (index > (size - 2L) / childrenPerNode) {
                break;
            }

            long firstChild =
                childrenPerNode * index + 1;

            long lastChild = firstChild + Math.min(
                childrenPerNode - 1,
                size - 1L - firstChild
            );

            int largestChildIndex = (int) firstChild;

            // Find the largest among all existing children.
            for (long i = firstChild + 1; i <= lastChild; i++) {

                if (heap.get((int) i) >
                    heap.get(largestChildIndex)) {

                    largestChildIndex = (int) i;
                }
            }

            // Stop if the parent is already larger.
            if (heap.get(index) >= heap.get(largestChildIndex)) {
                break;
            }

            swap(index, largestChildIndex);

            index = largestChildIndex;
        }
    }

    // Swap two elements
    private void swap(int first, int second) {

        int temp = heap.get(first);

        heap.set(first, heap.get(second));
        heap.set(second, temp);
    }
}