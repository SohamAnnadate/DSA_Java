public class ArraySum {
    public static int sum(int[] arr) {
        int Sum = 0;
        for(int i = 0; i < arr.length; i++) {
            Sum += arr[i];
        }
        return Sum;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println("Sum of Array Elements is : " + sum(arr));
    }
}