import java.util.*;

class Solution {
    
    static class File{
        String original;
        String head;
        int number;
        
        File(String file){
            this.original = file;
            
            // head 추출
            int start = 0;
            while(!Character.isDigit(file.charAt(start))){
                start++;
            }
            this.head = file.substring(0, start).toLowerCase();
            
            // number 추출
            int end = start;
            while(end<file.length() 
                && Character.isDigit(file.charAt(end)) 
                && end-start < 5){
                end++;
            }
            this.number = Integer.parseInt(file.substring(start, end));
        }
    }
    
    public String[] solution(String[] files) {
        int N = files.length;
        File[] arr = new File[N];
        
        for(int i=0; i<N; i++){
            arr[i] = new File(files[i]);
        }
        
        Arrays.sort(arr, (a,b)->{
            // head 비교
            int cmp = a.head.compareTo(b.head);
            if(cmp != 0) return cmp;
            
            // number 비교
            return Integer.compare(a.number, b.number);
        });
        
        String[] answer = new String[N];
        for(int i=0; i<N; i++){
            answer[i] = arr[i].original;
        }
        return answer;
    }

}