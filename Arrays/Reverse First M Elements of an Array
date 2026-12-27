/*
 * Problem 002: Reverse First M Elements of an Array
 * Difficulty: Easy
 * Topic: Arrays
 * Time Complexity: O(m)
 */
class ReverseFirstM {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int m = 3;

        int start = 0;
        int end = m - 1;

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        System.out.print("Reversed Array: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
