import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter base and power value to calculate :");
        int base= sc.nextInt();
        int power= sc.nextInt();

        System.out.println(computePower(base,power));
    }

    private static int computePower(int base,int power) {
        int result=1;
        for (int i=0;i<power;i++){
            result=result*base;
        }
        return result;
    }

    private static int efficientPower(int base,int power) {
        if(power==0){
            return 1;
        }
        int temp=efficientPower(base,power/2);

        temp=temp*temp;

        if (power%2==0){
            return temp;
        }else {
            return temp*base;
        }
    }
}






















