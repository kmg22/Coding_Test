import java.util.*;
import java.io.*;

public class Solution {
    public static int[][] solution(int[][] arr) {
        Arrays.sort(arr, (a,b)->Integer.compare(a[0], b[0]));

        List<int[]> list = new ArrayList<>();
        
        for(int[] curr : arr){
            if(list.isEmpty()){
                list.add(curr);
                continue;
            }

            int[] prev = list.get(list.size() - 1);
            if(prev[1] >= curr[0]){
                prev[1] = Math.max(prev[1], curr[1]);
            }else{
                list.add(curr);
            }

        }

        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {2, 6}, {8, 10}, {9, 12}};

        System.out.println(Arrays.deepToString(solution(arr)));
    }
}
