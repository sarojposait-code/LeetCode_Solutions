package Arrays;

import java.util.HashSet;

public class Leet06_349_intersectionOfArrays {
    public int[] intersectionArray(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> set1 = new HashSet<>();

        for(int num : nums1) {
            set.add(num);
        }
        for(int num : nums2) {
            if(set.contains(num)) {
                set1.add(num);
            }
        }
        int[] ans = new int[set1.size()];
        int k = 0;
        for(int num : set1) {
            ans[k++] = num;
        }

        return ans;

    }
}
