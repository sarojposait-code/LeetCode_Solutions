package Arrays;

import java.util.HashMap;

public class Leet7_169_majorityElement {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int ele : nums) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }


//        for(int i = 0; i < nums.length; i++){
//            if(!map.containsKey(nums[i])){
//                map.put(nums[i], 1);
//            }else{
//                map.put(nums[i], map.get(nums[i])+1);
//            }
//        }

        for(int key : map.keySet()){
            if(map.get(key)>nums.length/2) return key;
        }
    }
}
