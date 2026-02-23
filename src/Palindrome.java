import java.io.StringReader;
import java.util.Scanner;


public class Palindrome {



    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check palindrome:");
        int number=sc.nextInt();

        System.out.println(isPalindrome(number)?"it is palindrome":"it is not a palindrome");
    }

    private static boolean isPalindrome(int number) {
        int temp=number;
        int rev=0;
        int rem;

        while(temp>0){
            rem=temp%10;
            rev=rev*10+rem;
            temp=temp/10;
        }
        return rev==number;
    }
}
