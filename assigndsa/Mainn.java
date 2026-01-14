public class Mainn {
    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        System.out.println("Iterative Binary (Target 20): Index " + BinarySearch.iterativeBinary(arr, 20));
        System.out.println("Recursive Binary (Target 25): Index " + BinarySearch.recursiveBinary(arr, 25, 0, arr.length - 1));
        System.out.println("Recursive Linear (Target 12): Index " + RecursiveSearch.recursiveLinear(arr, 12, 0));
        System.out.println("Max Value: " + RecursiveSearch.findMax(arr, arr.length));
        System.out.println("Min Value: " + RecursiveSearch.findMin(arr, arr.length));
    }
}