package Arrays;

public class Leet01_189_LeftRotate {
        public void rotate(int[] nums, int k) {
            int n = nums.length - 1;
            k %= n;
            swap(nums, 0 , n);
            swap(nums, 0 , k - 1);
            swap(nums , k , n);
        }

        public void swap(int[] nums, int i , int j){
            while(i > j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++; j--;
            }
        }
}
