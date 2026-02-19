package palindromeChecker;

import welcome.WelcomeMessage;

import java.util.*;

public class PalindromeCheckerApp {
    static boolean checker(String str) {
        int length = str.length();
        str = str.toLowerCase();
        for (int i = 0; i < length / 2; i++) {
            if (str.charAt(i) != str.charAt(length - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            WelcomeMessage msg = new WelcomeMessage();
            msg.message();
            System.out.println("Please Press 'E' to Exit\nOr Press Any Key To Start");
            String E = sc.nextLine();
            if(E.equalsIgnoreCase("E")){
                break;
            }
            else {
                System.out.println("Please enter the string to be checked");
                String str = sc.nextLine();
                boolean result = checker(str);
                if (result) {
                    System.out.println("The String is a Palindrome");
                } else {
                    System.out.println("The String is not Palindrome");
                }
            }
        }
        System.out.println("Thanks For Using The App");
        System.out.println("Exiting");
    }
}
