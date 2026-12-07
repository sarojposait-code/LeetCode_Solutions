package Arrays;

import java.util.HashMap;

public class Leet07_169_majorityElement {

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        int ans1 = majorityElement(nums);
        int ans2 = majorityElement2(nums);

        System.out.println(ans1);
        System.out.println(ans2);
    }

    public static int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int ele : nums) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        // Alternative approach to counting frequency
        /*
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], 1);
            } else {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }
        */

        for (int key : map.keySet()) {
            if (map.get(key) > nums.length / 2) {
                return key;
            }
        }

        return -1;
    }

    // Method 2 - Boyer-Moore Voting Algorithm
    public static int majorityElement2(int[] nums) {
        int ele = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                ele = nums[i];
            }

            if (ele == nums[i]) {
                count++;
            } else {
                count--;
            }
        }

        return ele;
    }
}