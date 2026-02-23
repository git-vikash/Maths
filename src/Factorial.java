import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to find factorial:");
        long number=sc.nextLong();

        System.out.println("Factorial of "+number+" is "+factorialOf(number));
        System.out.println("Factorial of "+number+" is "+recurFact(number));
       System.out.println("trailing of "+number+" is "+trailingZeros(number));
    }

    private static long factorialOf(long number) {
        if(number==0) return 1;

        long factorial= 1;

        while(number>0){
            factorial=factorial*number;
            number--;
            //System.out.println(factorial);
        }
        return factorial;
    }

    private static long recurFact(long number){
        if(number==0) return 1;
        return number*recurFact(number-1);
    }

    private static long trailingZeros(long number){
        long facto=factorialOf(number);

        long count=0;
        while(facto>0){
            if(facto%10==0) {
                count++;
                facto=facto/10;
            }else{
                return count;
            }

        }
        return count;
    }
}
