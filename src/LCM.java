import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers to find LCM:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println("LCM using Euclidean is :"+findLCM(a,b));
    }

    private static int findLCM(int n1, int n2) {
        int a=n1,b=n2;
        int LCM=0;
        while(a!=b){
            if (a>b) a=a-b;
            else b=b-a;
        }

        LCM=(n1*n2)/a;

        return LCM;
    }
}
