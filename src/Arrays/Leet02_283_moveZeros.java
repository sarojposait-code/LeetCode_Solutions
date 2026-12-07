package Arrays;

public class Leet02_283_moveZeros {
    public void moveZeroes(int[] nums) {
        int i = 0, j = 0;
        while(i < nums.length){
            if(nums[i] == 0) i++;
            else{
                nums[j] = nums[i];
                j++; i++;
            }
        }

        while(j < nums.length) nums[j++] = 0;

    }
}
