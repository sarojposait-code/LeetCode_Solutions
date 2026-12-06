package Arrays;

public class Leet10_53_kadanesAlgo_MaxSubArray {
    // BRUTE FORCE will show tle
    public int maxSubArray1(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            int currSum = 0;
            for(int j = i; j < nums.length; j++){
                currSum += nums[j];
                maxSum = Math.max(currSum, maxSum);
            }
        }

        return maxSum;
    }

    //KADANES ALGO

    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            maxSum = Math.max(currSum, maxSum);

            if(currSum < 0) currSum = 0;
        }

        return maxSum;
    }


}
