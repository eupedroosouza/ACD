import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Util {

    private static final int RANDOM_ORIGIN = 0;
    private static final int RANDOM_BOUND = 500;

    public enum ArrayType {
        RANDOM, CRESCENT, DECRESCENT
    }

    public static Integer[] integerArray(ArrayType type, int size) {
        Integer[] arr = (Integer[]) Array.newInstance(Integer.class, size);
        switch (type) {
            case RANDOM -> {
                for (int i = 0; i < size; i++) {
                    arr[i] = ThreadLocalRandom.current().nextInt(RANDOM_ORIGIN, RANDOM_BOUND);
                }
            }
            case CRESCENT -> {
                for (int i = 0; i < size; i++) {
                    arr[i] = i + 1;
                }
            }
            case DECRESCENT -> {
                for (int i = size - 1; i >= 0; i--) {
                    arr[i] = i + 1;
                }
            }
        }
        return arr;
    }

    public static <T extends Comparable<T>> String arrayToString(T[] vec) {
        List<String> entries = new ArrayList<>();
        for (int i = 0; i < vec.length; i++) {
            T entry = vec[i];
            entries.add(i + ": " + entry.toString());
        }
        return "[" + String.join(", ", entries) + "]";
    }

    public static String listToString(List<?> list) {
        List<String> entries = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Object entry = list.get(i);
            entries.add(i + ": " + entry.toString());
        }

        return "[" + String.join(", ", entries) + "]";
    }

    // Check if was ordered correctly with comparing with Java Streams native sort
    public static <T extends Comparable<T>> boolean checkOrderedByArrays(T[] orig, T[] ordered) {
        List<T> orderedByStreams = Arrays.stream(orig).sorted().toList();
        boolean ord = true;
        for (int i = 0; i < orig.length; i++) {
            if (orderedByStreams.get(i).compareTo(ordered[i]) != 0) {
                ord = false;
                System.out.println(" Position: " + i);
                System.out.println(" Original: " + arrayToString(orig));
                System.out.println(" Ordered by Streams: " + listToString(orderedByStreams));
                System.out.println(" Ordered by implemente algorithm: " + arrayToString(ordered));
                break;
            }
        }
        return ord;

    }

    public static Integer minValue(Integer[] vec) {
        Integer min = vec[0];
        for (Integer val : vec) {
            if (val < min) {
                min = val;
            }
        }
        return min;
    }

    public static Integer  maxValue(Integer[] vec) {
        Integer max = vec[0];
        for (Integer val : vec) {
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

}
