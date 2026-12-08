import java.util.*;
import java.io.*;

public class Solution {
    public boolean main(String s){
        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray()){
            switch(c){
                case '(':
                case '[':
                case '{':
                    stack.add(c);
                    break;
                
                case ')':
                    if(stack.isEmpty() || stack.peek()!='(') return false;
                    break;
                case ']':
                    if(stack.isEmpty() || stack.peek()!='[') return false;
                    break;
                case '}':
                    if(stack.isEmpty() || stack.peek()!='{') return false;
                    break;
            }
        }

        return stack.isEmpty();
    }
}
