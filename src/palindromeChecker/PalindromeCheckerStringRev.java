package palindromeChecker;

import welcome.WelcomeMessage;

import java.util.Scanner;

public class PalindromeCheckerStringRev {
    static String revString(String s){
        int n = s.length();
        String str = "";
        for(int i = 0; i < n; i++){
            str += s.charAt(n-i-1);
        }
    return str;
    }

    static boolean checker(String s, String str){
        if(s.equalsIgnoreCase(str))
            return true;
        return false;
    }

    public static void main(String[] args){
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
                String s = revString(str);
                boolean result = checker(s, str);
                if (result) {
                    System.out.println("The String is a Palindrome ");
                } else {
                    System.out.println("The String is not Palindrome ");
                }
            }
        }
        System.out.println("Thanks For Using The App");
        System.out.println("Exiting...");
    }
}
