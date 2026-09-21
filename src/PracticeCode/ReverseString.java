package PracticeCode;

public class ReverseString {

    public static void main(String[] args) {

        String str = "Abhishek";

        // Version 1: Directly print in reverse
        System.out.print("1. Direct Print: ");
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
        System.out.println();


        // Version 2: Using String concatenation
        System.out.println(
                "2. String Concatenation: " + reverseUsingString(str)
        );


        // Version 3: Using StringBuilder
        System.out.println(
                "3. StringBuilder: " + reverseUsingStringBuilder(str)
        );


        // Version 4: Using StringBuilder reverse()
        System.out.println(
                "4. StringBuilder reverse(): " + reverseUsingBuiltIn(str)
        );


        // Version 5: Using Character Array
        System.out.println(
                "5. Character Array: " + reverseUsingCharArray(str)
        );


        // Version 6: Using Character Array + Two Pointer
        System.out.println(
                "6. Two Pointer: " + reverseUsingTwoPointer(str)
        );


        // Version 7: Using Recursion
        System.out.println(
                "7. Recursion: " + reverseUsingRecursion(str)
        );
    }


    // =========================================================
    // VERSION 2: String Concatenation
    // =========================================================

    public static String reverseUsingString(String str) {

        String reversedStr = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversedStr += str.charAt(i);
        }

        return reversedStr;
    }


    // =========================================================
    // VERSION 3: StringBuilder
    // Recommended interview approach
    // =========================================================

    public static String reverseUsingStringBuilder(String str) {

        StringBuilder reversedStr = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            reversedStr.append(str.charAt(i));
        }

        return reversedStr.toString();
    }


    // =========================================================
    // VERSION 4: StringBuilder reverse()
    // =========================================================

    public static String reverseUsingBuiltIn(String str) {

        return new StringBuilder(str)
                .reverse()
                .toString();
    }


    // =========================================================
    // VERSION 5: Character Array
    // =========================================================

    public static String reverseUsingCharArray(String str) {

        char[] chars = str.toCharArray();

        StringBuilder reversedStr = new StringBuilder();

        for (int i = chars.length - 1; i >= 0; i--) {
            reversedStr.append(chars[i]);
        }

        return reversedStr.toString();
    }


    // =========================================================
    // VERSION 6: Two Pointer
    // =========================================================

    public static String reverseUsingTwoPointer(String str) {

        char[] chars = str.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {

            char temp = chars[left];

            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }


    // =========================================================
    // VERSION 7: Recursion
    // =========================================================

    public static String reverseUsingRecursion(String str) {

        if (str == null || str.length() <= 1) {
            return str;
        }

        return reverseUsingRecursion(str.substring(1))
                + str.charAt(0);
    }
}