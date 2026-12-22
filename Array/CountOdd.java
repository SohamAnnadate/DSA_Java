public class CountOdd {
    public static int OddCnt(int[] arr) {
        int cnt = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 1) {
                cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println("Odd Number Count is : " + OddCnt(arr));
    }
}