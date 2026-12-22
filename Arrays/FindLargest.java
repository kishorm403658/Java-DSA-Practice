/*
 * Problem 001: Find the Largest Element in an Array
 *
 * Difficulty: Easy
 * Topic: Arrays
 *
 * Description:
 * Find the largest element present in the given array.
 *
 * Approach:
 * Assume the first element as maximum.
 * Traverse the array and update maximum
 * whenever a larger element is found.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
class FindLargest {
    public static void main(String[] args) {

        int[] arr = {10, 25, 8, 45, 32};

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Largest element: " + max);
    }
}
