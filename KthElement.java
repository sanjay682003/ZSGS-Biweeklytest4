package test;

public class KthElement {

    public static int findKthLargest(int[] nums, int k) {

        int n = nums.length;
        if(k>n || k==0) {
        	return 0;
        }

        for (int i = 0; i < k; i++) {

            int maxIndex = 0;

            
            for (int j = 1; j < n - i; j++) {
                if (nums[j] > nums[maxIndex]) {
                    maxIndex = j;
                }
            }

            int temp = nums[maxIndex];
            nums[maxIndex] = nums[n - 1 - i];
            nums[n - 1 - i] = temp;
        }

        return nums[n - k];
    }

    public static void main(String[] args) {

        int[] nums = {3,2,1,5,6,4};
        int k = 0;

        int result = findKthLargest(nums, k);

        System.out.println("Kth largest element: " + result);
    }
}