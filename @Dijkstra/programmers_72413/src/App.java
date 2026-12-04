import java.util.*;

class Solution {
    private static List<int[]>[] edges;
    private static final int INF = 1_000_000_000;
    public int solution(int n, int s, int a, int b, int[][] fares) {
        edges = new ArrayList[n+1];
        for(int i=1; i<=n; i++){
            edges[i] = new ArrayList<>();
        }
        
        for(int[] fare : fares){
            int u = fare[0];
            int v = fare[1];
            int cost = fare[2];
            
            edges[u].add(new int[] {v, cost});
            edges[v].add(new int[] {u, cost});
        }
        
        int[] distS = dijkstra(n, s);
        int[] distA = dijkstra(n, a);
        int[] distB = dijkstra(n, b);
        
        int answer = INF;
        
        for(int i=1; i<=n; i++){
            if (distS[i] == INF || distA[i] == INF || distB[i] == INF) continue;
            int cost = distS[i] + distA[i] + distB[i];
            answer = Math.min(answer, cost);
        }
        
        return answer;
    }
    
    private int[] dijkstra(int n, int start){
        int[] dist = new int[n+1];
        Arrays.fill(dist, INF);
        dist[start] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> a[1]-b[1]
        );
        
        pq.offer(new int[] {start, 0});
        
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            
            int curN = cur[0];
            int curC = cur[1];
            
            if(curC > dist[curN]) continue;
            
            for(int[] next : edges[curN]){
                int nextN = next[0];
                int nextC = next[1];
                
                if(dist[nextN] > curC + nextC){
                    dist[nextN] = curC + nextC;
                    pq.offer(new int[]{nextN, dist[nextN]});
                }
            }
        }
        return dist;
    }
}