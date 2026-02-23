import java.math.BigInteger;
import java.util.Scanner;

import static java.lang.Math.*;

public class FindDigitCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("------Find the number of digits in given number-----");
        System.out.println("Enter number:");

         Long number=sc.nextLong();

        System.out.println("iterative solution: "+iterativeSolution(number));
        System.out.println("recursive solution: "+recursiveSolution(number));
        System.out.println("logarithmic solution:"+logarithmicSolution(number));
    }

    /*logarithmic solution*/
    private static int logarithmicSolution(Long number) {
        return (int) floor(log10(number)+1);
    }

    /*iterative solution*/
    private static int iterativeSolution(Long number) {
        int count=0;
        while (number>0) {
            number = number / 10;
            count++;
        }
        return count;
    }

    /*recursive solution*/
    public static int recursiveSolution(Long number){
        if(number==0) return 0;
        return 1+ recursiveSolution(number/10);
    }


}
