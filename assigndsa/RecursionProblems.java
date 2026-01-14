public class RecursionProblems {

    // 1. Factorial of n
    // Base Case: if n is 0 or 1, return 1
    // Recursive Case: n * factorial(n - 1)
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // 2. Fibonacci at position n
    // Base Case: if n is 0 return 0, if 1 return 1
    // Recursive Case: fib(n-1) + fib(n-2)
    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Sum of Array Elements
    // Base Case: if index is out of bounds, return 0
    // Recursive Case: current element + sum of rest of array
    public static int sumArray(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + sumArray(arr, index + 1);
    }

    // 4. Check if Array is Sorted
    // Base Case: if we reach the last element, it's sorted (return true)
    // Recursive Case: if current > next, return false; else check next pair
    public static boolean isSorted(int[] arr, int index) {
        if (index >= arr.length - 1) return true;
        if (arr[index] > arr[index + 1]) return false;
        return isSorted(arr, index + 1);
    }

    // 5. Find Min and Max
    public static int findMin(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.min(arr[n - 1], findMin(arr, n - 1));
    }

    public static int findMax(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.max(arr[n - 1], findMax(arr, n - 1));
    }

    public static void main(String[] args) {
        // Test Cases
        System.out.println("1. Factorial of 5: " + factorial(5));
        System.out.println("2. Fibonacci at position 6: " + fibonacci(6));

        int[] arrSum = {2, 4, 6, 8};
        System.out.println("3. Sum of {2, 4, 6, 8}: " + sumArray(arrSum, 0));

        int[] arrSorted = {3, 5, 7, 9};
        System.out.println("4. Is {3, 5, 7, 9} sorted? " + isSorted(arrSorted, 0));

        System.out.println("5. Min: " + findMin(arrSum, arrSum.length) +
                ", Max: " + findMax(arrSum, arrSum.length));
    }
}