import java.util.Scanner;

public class TrailingZeroFactorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to find factorial:");
        int number=sc.nextInt();

        System.out.println("Factorial of "+number+" is "+countTrailingZero(number));

    }

    private static int countTrailingZero(int number) {
        int result=0;

        for(int i=5;i<=number;i=i*5)
            result=result + number/i;

        return result;
    }
}
