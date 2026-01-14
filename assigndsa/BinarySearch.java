public class BinarySearch {
    // 1. Iterative Binary Search
    public static int iterativeBinary(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // 2. Recursive Binary Search
    public static int recursiveBinary(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return recursiveBinary(arr, target, mid + 1, high);
        return recursiveBinary(arr, target, low, mid - 1);
    }
}