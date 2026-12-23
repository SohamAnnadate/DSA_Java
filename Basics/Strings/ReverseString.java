package Basics.Strings;
public class ReverseString {
    public static void main(String[] args) {
        String str = "bye";
        char[] arr = str.toCharArray();
        char[] temp = new char[arr.length];
        for(int i = 0; i < arr.length; i++) {
            temp[temp.length - i - 1] = arr[i];
        }
        for(int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
        System.out.println(arr);
    }
}
