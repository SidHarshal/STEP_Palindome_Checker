package palindromeChecker;
import stack.Stack;
import queue.Queue;
import welcome.WelcomeMessage;

import java.util.Scanner;

public class PalindromeCheckerStackQueue {

    static boolean checker(String str){
        Stack stack = new Stack(str.length());
        Queue queue = new Queue(str.length());
        String s = str.toLowerCase();
        for(int i = 0; i < str.length(); i++){
            stack.push(s.charAt(i));
            queue.enqueue(s.charAt(i));
        }
        for(int i = 0; i < str.length(); i++){
            char cS = stack.pop(); *
            char cQ = queue.dequeue();
            if(cS!=cQ){
                return false;
            }
        }
        return true;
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
