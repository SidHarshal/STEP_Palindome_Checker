package palindromeChecker;

import welcome.WelcomeMessage;

import java.util.Scanner;

public class PalindromeCheckerHardCoded {
    static boolean checker(StringBuilder str1){
        String original = str1.toString();
        String reversed = new StringBuilder(original)
                .reverse()
                .toString();
        return original.equals(reversed);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while (true) {
        StringBuilder str1 = new StringBuilder("GOAT");
        StringBuilder str2 = new StringBuilder("RACECAR");
            WelcomeMessage msg = new WelcomeMessage();
            msg.message();
            System.out.println("Please Press 'E' to Exit\nOr Press Any Key To Start");
            String E = sc.nextLine();
            if(E.equalsIgnoreCase("E")){
                break;
            }
            else {
                System.out.println("Strings to be checked are 'GOAT' and 'RACER");
                System.out.println(("Press 1 to check 'GOAT' and Press 2 to check 'RACER'"));
                int i = sc.nextInt();
                if(i==1) {
                    boolean result = checker(str1);
                    if (result) {
                        System.out.println("The String 'GOAT' is a Palindrome");
                    } else {
                        System.out.println("The String 'GOAT' is not Palindrome");
                    }
                } else if (i==2) {
                    boolean result = checker(str2);
                    if (result) {
                        System.out.println("The String 'RACECAR' is a Palindrome");
                    } else {
                        System.out.println("The String 'RACECAR' is not Palindrome");
                    }
                }
                else{
                    System.out.println("Pressed the wrong number");
                }
            }
        }
        System.out.println("Thanks For Using The App");
        System.out.println("Exiting...");

    }

}
