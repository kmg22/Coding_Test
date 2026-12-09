import java.io.*;
import java.util.*;

public class Solution {
    public static int main(int[] nums, int k) throws Exception {
        Queue<Integer> pq = new PriorityQueue<>();

        for(int num : nums){
            pq.offer(num);

            if(pq.size() > k){
                pq.poll();
            }
        }

        return pq.peek();
    }
}
