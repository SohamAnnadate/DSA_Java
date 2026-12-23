public class CheckSortArray {
    public static boolean ChkArrSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if(arr[i] > arr[i+1]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        // int[] arr = {1,2,3,4,5};
        int[] arr = {5,4,6,7,8};
        System.out.println(ChkArrSort(arr));
    }
}
