public class Main {

    public static void main(String[] args) {

        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);

        int[] values = {100, 90, 80, 70, 60, 50, 40, 30};

        for (int value : values) {
            heap.insert(value);
        }

        System.out.println("Pop: " + heap.popMax());
        System.out.println("Pop: " + heap.popMax());
        System.out.println("Pop: " + heap.popMax());

        // Test duplicate values
        PowerOfTwoMaxHeap duplicateHeap =
            new PowerOfTwoMaxHeap(1);

        duplicateHeap.insert(50);
        duplicateHeap.insert(50);
        duplicateHeap.insert(20);

        System.out.println("Duplicate test: "
            + duplicateHeap.popMax());

        // Test very large exponent
        PowerOfTwoMaxHeap largeHeap =
            new PowerOfTwoMaxHeap(100);

        largeHeap.insert(10);
        largeHeap.insert(100);
        largeHeap.insert(50);

        System.out.println("Large exponent test: "
            + largeHeap.popMax());

        // Test negative values
        PowerOfTwoMaxHeap negativeHeap =
            new PowerOfTwoMaxHeap(2);

        negativeHeap.insert(-10);
        negativeHeap.insert(-50);
        negativeHeap.insert(-2);

        System.out.println("Negative test: "
            + negativeHeap.popMax());
    }
}