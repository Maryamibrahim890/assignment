public class RecursiveSearch {
    // 3. Recursive Linear Search
    public static int recursiveLinear(int[] arr, int target, int index) {
        if (index >= arr.length) return -1;
        if (arr[index] == target) return index;
        return recursiveLinear(arr, target, index + 1);
    }

    // 4. Recursive Min and Max
    public static int findMax(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.max(arr[n - 1], findMax(arr, n - 1));
    }

    public static int findMin(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.min(arr[n - 1], findMin(arr, n - 1));
    }
}