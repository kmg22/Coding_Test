import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String, Integer> cum = new HashMap<>();
        Map<String, Integer> log = new HashMap<>();
        
        for(String record : records){
            String[] input = record.split(" ");
            
            int minutes = getMinutes(input[0]);
            String number = input[1];
            String state = input[2];
            
            if(state.equals("IN")){
                log.put(number, minutes);
            }else{
                int in = log.remove(number);
                int interval = minutes - in;
                //cum.put(number, cum.getOrDefault(number, 0)+interval);
                cum.merge(number, interval, Integer::sum);
            }
        }
        
        // 출차 기록 없는 차량
        int out = getMinutes("23:59");
        for(String number : log.keySet()){
            int interval = out - log.get(number);
            //cum.put(number, cum.getOrDefault(number, 0)+interval);
            cum.merge(number, interval, Integer::sum);
        }
        
        // 차량 번호 기준 오름차순
        List<String> keys = new ArrayList<>(cum.keySet());
        Collections.sort(keys);
        
        int[] answer = new int[keys.size()];
        
        // 요금 계산
        int basicTime = fees[0];
        int basicFee = fees[1];
        int unitTime = fees[2];
        int unitFee = fees[3];
        
        for(int i=0; i<keys.size(); i++){
            int cumTime = cum.get(keys.get(i));
            int fee = basicFee;
            //System.out.println(key+" " +cumTime);
            if(cumTime>basicTime){
                fee += ((cumTime-basicTime+unitTime-1)/unitTime)*unitFee;
            }
            answer[i] = fee;
        }
        
        return answer;
    
    }
    
    int getMinutes(String time){
        String[] t = time.split(":");
        return Integer.parseInt(t[0])*60 + Integer.parseInt(t[1]);
    }
}