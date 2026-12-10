import java.util.*;

public class Solution {
    public int[] solution(int[] arr) {
        Queue<Integer> q = new ArrayDeque<>();
        int N = arr.length;
        int[] answer = new int[N];

        for(int i=0; i<N; i++){
            int time = arr[i];
            q.offer(time);

            while(!q.isEmpty() && q.peek() <= time-3){
                q.poll();
            }

            answer[i] = q.size();
        }
        return answer;
    }
}
