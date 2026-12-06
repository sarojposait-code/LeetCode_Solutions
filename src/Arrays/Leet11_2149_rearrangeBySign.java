package Arrays;

public class Leet11_2149_rearrangeBySign {


    public int[] rearrangeArray1(int[] nums) {
        int n = nums.length;
        int[] arr1 = new int[n/2];
        int[] arr2 = new int[n/2];
        int i = 0, j = 0;
        for(int ele : nums){
            if(ele > 0) arr1[i++] = ele;
            else arr2[j++] = ele;
        }
        int m = 0, t = 0, k = 0;
        while(m < arr1.length || t < arr2.length){
            nums[k++] = arr1[m++];
            nums[k++] = arr2[t++];
        }

        return nums;
    }

    // optimal

    public int[] rearrangeArray(int[] nums) {
        int[] arr = new int[nums.length];
        int i = 0, j = 1;

        for (int ele : nums) {
            if (ele > 0) {
                arr[i] = ele;
                i += 2;
            } else {
                arr[j] = ele;
                j += 2;
            }
        }

        return arr;
    }
}
