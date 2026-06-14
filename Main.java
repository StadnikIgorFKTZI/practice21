import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Size: ");
        int size = sc.nextInt();

        System.out.print("Min: ");
        int min = sc.nextInt();

        System.out.print("Max: ");
        int max = sc.nextInt();

        int[] base = generateArray(size, min, max);

        int[] mergeArr = base.clone();
        int[] countArr = base.clone();

        System.out.println("\n=== BEFORE SORT ===");
        printArray(base);

        // MERGE SORT
        LocalTime start = LocalTime.now();
        mergeSort(mergeArr);
        LocalTime end = LocalTime.now();
        printResult("Merge Sort", mergeArr, start, end);

        // COUNTING SORT
        start = LocalTime.now();
        countSort(countArr, min, max);
        end = LocalTime.now();
        printResult("Counting Sort", countArr, start, end);
    }

    // ================= MERGE SORT =================

    public static void mergeSort(int[] arr) {
        if (arr.length <= 1) return;

        int mid = arr.length / 2;

        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        for (int i = 0; i < mid; i++) left[i] = arr[i];
        for (int i = mid; i < arr.length; i++) right[i - mid] = arr[i];

        mergeSort(left);
        mergeSort(right);

        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    // ================= COUNTING SORT =================

    public static void countSort(int[] arr, int min, int max) {
        int range = max - min + 1;
        int[] count = new int[range];

        for (int value : arr) {
            count[value - min]++;
        }

        int index = 0;

        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) {
                arr[index++] = i + min;
            }
        }
    }

    // ================= HELPERS =================

    public static int[] generateArray(int size, int min, int max) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * (max - min + 1)) + min;
        }

        return arr;
    }

    public static void printArray(int[] arr) {
        for (int v : arr) {
            System.out.print(v + " ");
        }
        System.out.println();
    }

    public static void printResult(String name, int[] arr, LocalTime start, LocalTime end) {
        long ms = java.time.Duration.between(start, end).toMillis();
        long ns = java.time.Duration.between(start, end).toNanos();

        System.out.println("\n--- " + name + " ---");
        printArray(arr);
        System.out.println("Time: " + ms + " ms (" + ns + " ns)");
    }
}
