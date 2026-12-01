package Arrays;

public class Leet0_485_findMaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxcount = 0;
        int i = 0;

        while(i < nums.length){

            if(nums[i] == 1) count++;
            else count = 0;

            i++;

            if(count >= maxcount) maxcount = count;
        }


        return maxcount;
    }
}
