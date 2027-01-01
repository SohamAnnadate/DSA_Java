// SumofDigitsinaGivenNumber

class SumofDigitsinaGivenNumber {
    public static int addDigits(int num) {
        if(num < 10) return num;
        int sum = sumDigit(num); //61

        return addDigits(sum);
    }
    private static int sumDigit(int num) {
        if(num == 0) return 0;
        return sumDigit(num / 10) + (num % 10);
    }
    public static void main(String[] args) {
        int num = 529;
        System.out.println(addDigits(num));
    }
}