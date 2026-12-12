import java.util.Arrays;

public class Practice {


    public static void sort(int[] arr){
        int N = arr.length;

        // 1. 최대 힙 생성
        for(int i=N/2-1; i>=0; i--){
            // 마지막 부모 노드부터 역순으로 siftDown
            siftDown(arr, i, N);
        }

        for(int i=N-1; i>0; i--){
            /*
                a) root 값 <-> 마지막 배열
                b) heap size - 1
                c) siftDown // 최대힙 복원
            */
            swap(arr, 0, i);
            siftDown(arr, 0, i);
        }
    }

    public static void siftDown(int[] arr, int index, int size){
        // Max Heap
        while(index*2+1 < size){
            int left = index*2+1;
            int right = index*2+2;

            int max = left;
            if(right < size &&  arr[right] > arr[left]){
                max = right;
            }

            if(arr[index] >= arr[max]) break;

            swap(arr, index, max);
            index = max;
        }
    }

    public static void swap(int[] arr, int a, int b){
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }

    public static void main(String[] args){
        int[] arr = {4, 10, 3, 5, 1};

        sort(arr);

        System.out.println(Arrays.toString(arr)+"good");
        // [1, 3, 4, 5, 10]
    }
}
