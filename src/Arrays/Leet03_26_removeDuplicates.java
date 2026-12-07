package Arrays;

public class Leet03_26_removeDuplicates {
    public int removeDuplicates(int[] nums) {
        int k = 1;
        for(int i = 0; i < nums.length - 1; i++){
            if(nums[i] != nums[i+1]){
                nums[k] = nums[i+1];
                k++;
            }
        }


        return k;
    }
}
