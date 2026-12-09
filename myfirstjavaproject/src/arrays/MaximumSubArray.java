package arrays;

public class MaximumSubArray {

	public static void main(String[] args) {

		int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

		int currentSum = 0;

		int maxSum = Integer.MIN_VALUE;

		for (int i = 0; i < nums.length; i++) {
			currentSum = currentSum + nums[i];

			if (currentSum > maxSum) {
				maxSum = currentSum;
			}
			if (currentSum < 0) {
				currentSum = 0;
			}
		}
		System.out.println("Maximum subarray sum:" + maxSum);
	}

}
