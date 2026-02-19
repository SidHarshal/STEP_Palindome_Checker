package palindromeChecker;
import stack.Stack;
import welcome.WelcomeMessage;

import java.util.Scanner;

public class PalindromeCheckerStack {
    static boolean checkStack(String str){
        str = str.toLowerCase();
        int length = str.length();
        Stack stack = new Stack(length);
        for(int i = 0; i < length; i++){
            stack.push(str.charAt(i));
        }
        StringBuilder rev = new StringBuilder();
        for(int i = 0; i < length; i++){
            rev.append(stack.pop());
        }
        return str.equals(rev.toString());
    }
    public static void main(String [] args1){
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
                boolean result = checkStack(str);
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

