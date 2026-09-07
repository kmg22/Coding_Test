import java.util.*;

class Solution {
    public int solution(int N, int number) {
        List<Set<Integer>> setList = new ArrayList<>();
        for(int i=0; i<=8; i++){
            setList.add(new HashSet<>());
        }
        
        int base = 0;
        
        for(int i=1; i<=8; i++){
            base = base*10 + N;
            setList.get(i).add(base);
            
            for(int j=1; j<i; j++){
                Set<Integer> set1 = setList.get(j);
                Set<Integer> set2 = setList.get(i-j);
                
                for(int op1 : set1){
                    for(int op2 : set2){
                        setList.get(i).add(op1 + op2);
                        setList.get(i).add(op1 - op2);
                        setList.get(i).add(op1 * op2);
                        if(op2 != 0){
                            setList.get(i).add(op1 / op2);
                        }
                    }
                }
            }
            
            if(setList.get(i).contains(number)){
                return i;
            }
        }
        return -1;
    }
}