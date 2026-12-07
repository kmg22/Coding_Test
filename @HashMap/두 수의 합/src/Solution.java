import java.util.*;
import java.io.*;

public class Solution {
    public int[] solution(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];

            if(hm.containsKey(diff)){
                return new int[]{hm.get(diff), i};
            }

            hm.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}
