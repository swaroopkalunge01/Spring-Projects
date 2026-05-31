package Cognition_Programs;
public class MedianOfTwoSortedArrays {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Make sure nums1 is the smaller array to optimize binary search
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;

        while (low <= high) {
            int partitionX = (low + high) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2[partitionY];

            // Check if correct partition is found
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                // Odd length combined
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeftX, maxLeftY);
                } else { // Even length combined
                    return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
                }
            } else if (maxLeftX > minRightY) {
                // Move left in nums1
                high = partitionX - 1;
            } else {
                // Move right in nums1
                low = partitionX + 1;
            }
        }

        // Input arrays were not sorted or invalid
        throw new IllegalArgumentException("Input arrays are not sorted properly.");
    }

    // Main method to test the function
    public static void main(String[] args) {
        int[] nums1a = {1, 3};
        int[] nums2a = {2};
        System.out.println("Median: " + findMedianSortedArrays(nums1a, nums2a)); // Output: 2.0

        int[] nums1b = {1, 2};
        int[] nums2b = {3, 4};
        System.out.println("Median: " + findMedianSortedArrays(nums1b, nums2b)); // Output: 2.5

        int[] nums1c = {0, 0};
        int[] nums2c = {0, 0};
        System.out.println("Median: " + findMedianSortedArrays(nums1c, nums2c)); // Output: 0.0

        int[] nums1d = {};
        int[] nums2d = {1};
        System.out.println("Median: " + findMedianSortedArrays(nums1d, nums2d)); // Output: 1.0

        int[] nums1e = {2};
        int[] nums2e = {};
        System.out.println("Median: " + findMedianSortedArrays(nums1e, nums2e)); // Output: 2.0
    }
}
