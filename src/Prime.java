import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check prime:");
        int number= sc.nextInt();

        System.out.println(isPrime(number));
        System.out.println(isPrimeOptimize(number));
    }

    private static String isPrimeOptimize(int number) {  //complexity is O(sqrt(n))
        if (number==1) return "not prime";

        for(int i=2;i*i<=number;i++)
            if (number%i==0) return "not prime";

        return "prime";
    }

    private static String isPrime(int number) {    //complexity is O(n)
        if (number==1) return "not prime";

        for (int i=2;i<number;i++)
            if (number%i==0) return "not prime";
        return "prime";
    }


}
