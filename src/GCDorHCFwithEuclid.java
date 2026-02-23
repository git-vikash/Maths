import java.util.Scanner;

public class GCDorHCFwithEuclid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers to find HCF:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println("HCF using Euclidean is :"+findHCFEuclide(a,b));
        System.out.println("HCF using  modified Euclidean is :"+findHCFbetterEuclide(a,b));
    }

    private static int findHCFbetterEuclide(int a, int b) {
        if(b==0){
            return a;
        }
        return findHCFbetterEuclide(b,a%b);
    }



    private static int findHCFEuclide(int a, int b) {

        while(a!=b){
            if (a>b) a=a-b;
            else b=b-a;
        }
        return a;
    }


}
