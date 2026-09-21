package PracticeCode;

public class ReverseString {
    public static void main(String[] args) {

        String str = "Abhishek";

        reverseString(str);
        System.out.println("Reversed String: " + reverseString(str));

    }

    public static String reverseString(String str){
        String reversedStr = "";
        for(int i = str.length() -1; i >= 0; i--){
            reversedStr += str.charAt(i);
        }
        return reversedStr;
    }
}
