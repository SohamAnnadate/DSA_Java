class SumOfFirstNNumbers {
    public static int NnumbersSum(int N) {
        //your code goes here
        // int sum = 0;
        // for(int i = 1; i <= N; i++) {
        //     sum += i;
        // }
        // return sum;
        if(N == 0) return 0;

        return N + NnumbersSum(N-1);
    }
    public static void main(String[] args) {
        int N = 4;
        System.out.println(NnumbersSum(N));
    }
}