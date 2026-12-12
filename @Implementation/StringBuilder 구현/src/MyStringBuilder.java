import java.util.*;

public class MyStringBuilder {
    private char[] buffer = new char[16];
    private int size = 0;

    public MyStringBuilder append(char c){
        ensureCapacity(size+1);
        buffer[size++] = c;
        return this;
    }

    public MyStringBuilder append(String str){
        ensureCapacity(size+str.length());
        
        for(char c : str.toCharArray()){
            buffer[size++] = c;
        }

        return this;
    }

    private void ensureCapacity(int required){
        if(required < buffer.length) return;

        int newCapacity = Math.max(buffer.length*2, required);
        buffer = Arrays.copyOf(buffer, newCapacity);
    }

    public int length(){
        return size;
    }

    public int capacity(){
        return buffer.length;
    }

    public char charAt(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }

        return buffer[index];
    }

    public MyStringBuilder reverse(){
        int left = 0;
        int right = size-1;

        while(left < right){
            char tmp = buffer[right];
            buffer[right] = buffer[left];
            buffer[left] = tmp;

            left++;
            right--;
        }
        return this;
    }

    public void clear(){
        size = 0;
    }

    @Override
    public String toString(){
        return new String(buffer, 0, size);
    }
}