import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BucketSort {

    public static void sort(Integer[] A) {
        int n = A.length;

        int min = Util.minValue(A);
        int max = Util.maxValue(A);

        double range = max - min;
        if (range == 0.0) {
            return;
        }

        List<List<Integer>> buckets = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Integer val : A) {
            double normalized = (val - min) / range;
            int bucketIdx = (int) (normalized * (n - 1));
            buckets.get(bucketIdx).add(val);
        }

        int index = 0;
        for (List<Integer> bucket : buckets) {
            if (bucket.isEmpty()) {
                continue;
            }
            Integer[] bucketArr = bucket.toArray(new Integer[0]);
            InsertionSort.sort(bucketArr);
            for (Integer val : bucketArr) {
                A[index++] = val;
            }
        }
    }

    static void main() {
        Integer[] arr = Util.integerArray(Util.ArrayType.RANDOM, 50);
        Integer[] cpy = Arrays.copyOf(arr, arr.length);
        System.out.println("Input: " + Util.arrayToString(arr));
        sort(cpy);
        System.out.println("Sorted: " + Util.arrayToString(cpy));
        System.out.println("Ordered: " + (Util.checkOrderedByArrays(arr, cpy) ? "Successfully" : "Fail"));
    }

}