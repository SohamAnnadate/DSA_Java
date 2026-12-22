import java.util.*;
public class ReverseArray {
    public static int[] ArrRev(int[] arr, int n) {
        int[] temp = new int[n];
        for(int i = 0; i < n; i++) {
            temp[n - i - 1] = arr[i];
        }
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int n  = arr.length;
        int[] result = ArrRev(arr, n);
        System.out.println("Reverse Array is : " + Arrays.toString(result));
    }
}
