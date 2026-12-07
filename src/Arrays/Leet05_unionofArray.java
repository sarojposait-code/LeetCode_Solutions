package Arrays;
import java.util.*;

public class Leet05_unionofArray {
    // my code

    public ArrayList<Integer> unionArray(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        HashSet<Integer> set = new HashSet<>();
        int i = 0 ,j = 0;
        ArrayList<Integer> arr = new ArrayList<>();


        while(i < m && j < n){
            if(nums1[i] > nums2[j]){
                if(!set.contains(nums2[j])){
                    arr.add(nums2[j]);
                    set.add(nums2[j]);
                }
                j++;
            }else{
                if(!set.contains(nums1[i])){
                    arr.add(nums1[i]);
                    set.add(nums1[i]);
                }
                i++;
            }
        }

        while(i < m){
            if(!set.contains(nums1[i])){
                arr.add(nums1[i]);
                set.add(nums1[i]);
            }
            i++;
        }
        while(j < n){
            if(!set.contains(nums2[j])){
                arr.add(nums2[j]);
                set.add(nums2[j]);
            }
            j++;
        }

        return arr;
    }

    // Chatgpt code......

    public int[] UnionArray(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        int i = 0, j = 0, k = 0;

        int[] ans = new int[n + m];

        while(i < n && j < m) {
            int ele;

            if(nums1[i] < nums2[j]) {
                ele = nums1[i++];
            }
            else if(nums1[i] > nums2[j]) {
                ele = nums2[j++];
            }
            else {
                ele = nums1[i];
                i++;
                j++;
            }

            if(k == 0 || ans[k-1] != ele) {
                ans[k++] = ele;
            }
        }

        while(i < n) {
            if(k == 0 || ans[k-1] != nums1[i]) {
                ans[k++] = nums1[i];
            }
            i++;
        }

        while(j < m) {
            if(k == 0 || ans[k-1] != nums2[j]) {
                ans[k++] = nums2[j];
            }
            j++;
        }

        return Arrays.copyOf(ans, k);
    }


}
