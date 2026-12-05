import java.util.*;

class Solution {
    private static int MAX = 1_000_000_000;
    
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        
        List<int[]>[] edges = new ArrayList[N+1];
        for(int i=1; i<=N; i++){
            edges[i] = new ArrayList<>();
        }
        
        for(int[] v : road){
            int v1 = v[0];
            int v2 = v[1];
            int c = v[2];
            edges[v1].add(new int[]{v2, c});
            edges[v2].add(new int[]{v1, c});
        }
        
        int[] dist = new int[N+1]; //1->N번 마을 배달 시간
        Arrays.fill(dist, MAX);
        dist[1] = 0;
        
        search(edges, dist);
        
        for(int d : dist){
            if(d > K) continue;
            answer++;
        }
        
        return answer;
    }
    
    void search(List<int[]>[] edges, int[] dist){
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.offer(new int[]{1, 0});
        
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int currN = curr[0];
            int currC = curr[1];
            
            if(currC > dist[currN]) continue;
            
            for(int[] next : edges[currN]){
                int nextN = next[0];
                int nextC = next[1];
                
                if(dist[nextN] > dist[currN] + nextC){
                    dist[nextN] = dist[currN] + nextC;
                    pq.offer(new int[]{nextN, dist[nextN]});
                }
            }
        }
    }
}