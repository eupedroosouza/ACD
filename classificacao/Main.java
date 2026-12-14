import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static final int SAMPLE_SIZE = 50;

    static void main(String[] args) {

        final Scanner scanner = new Scanner(System.in);

        Integer[] list = new Integer[SAMPLE_SIZE];
        // Sel
        // 1 = random
        // 2 = crescent
        // 3 = decrescent
        System.out.println("Select mode: ");
        System.out.println("[1] - Random");
        System.out.println("[2] - Crescent");
        System.out.println("[3] - Decrescent");
        int sel = scanner.nextInt();
        if (sel == 1) {
            for (int i = 0; i < SAMPLE_SIZE; i++) {
                list[i] = ThreadLocalRandom.current().nextInt(0, 500);
            }
        } else if (sel == 2) {
            for (int i = 1; i <= SAMPLE_SIZE; i++) {
                list[i] = i;
            }

        } else if (sel == 3) {
            for (int i = SAMPLE_SIZE - 1; i >= 0; i--) {
                list[i] = i + 1;
            }
        } else {
            System.out.println("Invalid mode select: " + sel);
            return;
        }


        System.out.println("Original: " + Util.arrayToString(list));

        System.out.println();


        // Bubble
        Integer[] copy = list.clone();
        Iteration bubbleSort = new Iteration();
        BubbleSort.sort(list.clone(), bubbleSort);
        System.out.println("BubbleSort:");
        System.out.println(" Ordered: " + Util.arrayToString(list));
        System.out.println(" Swaps: " + bubbleSort.getSwaps());
        System.out.println(" Iterations: " + bubbleSort.getIterations());
        System.out.println(" Check: " + (Util.checkOrderedByArrays(list, copy) ? "OK!" : "Invalid order"));

        System.out.println();

        // Selection
        copy = list.clone();
        Iteration selectionSort = new Iteration();
        SelectionSort.sort(copy, selectionSort);
        System.out.println("SelectionSort:");
        System.out.println(" Ordered: " + Util.arrayToString(list));
        System.out.println(" Swaps: " + selectionSort.getSwaps());
        System.out.println(" Iterations: " + selectionSort.getIterations());
        System.out.println(" Check: " + (Util.checkOrderedByArrays(list, copy) ? "OK!" : "Invalid order"));

        System.out.println();

        // Shell
        copy = list.clone();
        Iteration shellSort = new Iteration();
        ShellSort.sort(copy, shellSort);
        System.out.println("ShellSort:");
        System.out.println(" Ordered: " + Util.arrayToString(copy));
        System.out.println(" Swaps: " + selectionSort.getSwaps());
        System.out.println(" Iterations: " + shellSort.getIterations());
        System.out.println(" Check: " + (Util.checkOrderedByArrays(list, copy) ? "OK!" : "Invalid order"));

    }

}
