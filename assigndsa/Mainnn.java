import java.util.Arrays;

public class Mainnn {
    public static void main(String[] args) {
        int[] arr1 = {5, 1, 4, 2, 8};
        int[] arr2 = {5, 1, 4, 2, 8};

        MergeSort.sort(arr1, 0, arr1.length - 1);
        System.out.println("Merge Sort Result: " + Arrays.toString(arr1));

        QuickSort.sort(arr2, 0, arr2.length - 1);
        System.out.println("Quick Sort Result: " + Arrays.toString(arr2));
    }
}