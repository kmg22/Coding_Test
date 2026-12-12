import java.util.*;

public class HeapSort {

    public static void sort(int[] arr){
        int N = arr.length;

        // 1. Max Heap 생성
        for(int i = N / 2 - 1; i >= 0; i--){
            siftDown(arr, i, N);
        }

        // 2. 최댓값을 배열의 뒤쪽부터 배치
        for(int i = N - 1; i > 0; i--){
            swap(arr, 0, i);

            // 정렬된 영역을 제외하고 Heap 복구
            siftDown(arr, 0, i);
        }
    }

    private static void siftDown(
            int[] arr, int index, int size){

        while(index * 2 + 1 < size){
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int max = left;

            // 두 자식 중 큰 값 선택
            if(right < size && arr[right] > arr[left]){
                max = right;
            }

            // Max Heap 조건을 만족하면 종료
            if(arr[index] >= arr[max]) break;

            swap(arr, index, max);
            index = max;
        }
    }

    private static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args){
        int[] arr = {4, 10, 3, 5, 1};

        sort(arr);

        System.out.println(Arrays.toString(arr));
        // [1, 3, 4, 5, 10]
    }
}