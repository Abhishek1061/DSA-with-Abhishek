package PracticeCode;

public class ReverseString {
    public static void main(String[] args) {

        String str = "Abhishek";
        System.out.println("Reversed String: " + reverseString(str));

    }

    public static String reverseString(String str){
        StringBuilder reversedStr = new StringBuilder();
        for(int i = str.length() -1; i >= 0; i--){
            reversedStr.append(str.charAt(i));
        }
        return reversedStr.toString();
    }
}
