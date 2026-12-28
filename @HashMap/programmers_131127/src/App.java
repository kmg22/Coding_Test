import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        Map<String, Integer> sale = new HashMap<>(); // 10일간의 할인 품목, 개수
        
        int result=0;
        for(int day=0; day<discount.length; day++){
            String in = discount[day];
            sale.put(in, sale.getOrDefault(in, 0)+1);
            
            if(day>=10){
                String out = discount[day-10];
                
                if(sale.get(out) == 1){
                    sale.remove(out);
                }else{
                    sale.put(out, sale.get(out)-1);
                }
            }
            
            
            if(day>=9 && satisfy(want, number, sale)){
                result++;
            }
        }
        
        return result;
    }
    
    static boolean satisfy(String[] want, int[] number, Map<String, Integer> sale){
        for(int i=0; i<want.length; i++){
            
            if(sale.getOrDefault(want[i], 0) < number[i]){
                return false;
            }
        }
        
        return true;
    }
}