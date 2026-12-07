package Arrays;

public class Leet09_75_sortColors {

    // BUBBLE SORT
    public void sortColors(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n; i++){
            int swap = 0;
            for(int j = 0; j < n - i - 1; j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                    swap++;
                }
            }

            if(swap == 0) break;
        }
    }

    // QUICK SORT

    public void quickSort(int[] nums,int start, int end) {
        if(start >= end) return;

        int pivot = pivotPoint(nums ,start , end);

        quickSort(nums,start,pivot-1);
        quickSort(nums,pivot+1,end);

    }

    public int pivotPoint(int[] nums, int start, int end ){
        int pivot = nums[end];
        int i = start - 1;

        for(int j = start; j < end ; j++){
            if(nums[j] < pivot){
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        i++;
        int temp = nums[end];
        nums[end] = nums[i];
        nums[i] = temp;

        return i;
    }
}
