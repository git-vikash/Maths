package patterns;

import java.util.Scanner;

public class SquareShape {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size:");
        int size=sc.nextInt();

        /*for (int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                System.out.print("*");
            }
            System.out.println("");
        }*/

       /* for (int i=0; i<size;i++){
            for (int j=0; j<size;j++){
                if(i>0 & j>0 & j<size-1 & i<size-1) {
                    System.out.print(" ");
                }
                    System.out.print("*");
            }
            System.out.println();
        }*/

        /*for (int i=0;i<size;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/
        /*for (int i=0;i<size;i++){
            for(int j=0;j<size-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/

        /*for (int i=0;i<size;i++){
            for (int j=0;j<size-i;j++){
                System.out.print(" ");
            }

            for (int k=0;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }*/

        /*for (int i=0;i<size;i++){
            for (int j=0;j<=i;++j){
                System.out.print(j+1+" ");
            }
            System.out.println();
        }*/

        /*for (int i=0;i<size;i++){
            for (int j=0;j<size-i;j++){
                System.out.print(j+1+" ");
            }
            System.out.println();
        }*/
        /*int count=1;
        for (int i=0;i<size;i++){

            for (int j=0;j<=i;j++){
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }*/

        /*int k=1;
        for (int i=0;i<size;i++){

            if(k==0)k=1;
            else k=0;
            int l=k;
            for (int j=0;j<=i;j++){
                System.out.print(l+" ");
                if(l==0)l=1;
                else l=0;
            }
            System.out.println();
        }*/

        /*for (int i=1;i<=size;i++){
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            for (int j=1;j<=2*(size-i);j++){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i=size;i>=1;i--){
            for (int j=0;j<i;j++){
                System.out.print("*");
            }
            for (int j=0;j<2*(size-i);j++){
                System.out.print(" ");
            }
            for (int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/

        /*for (int i=0;i<size;i++){
            for (int j=size-i;j>0;j--){
                System.out.print(" ");
            }
            for (int j=0;j<size;j++){
                System.out.print("*");
            }
            System.out.println();
        }*/

        /*for (int i=1;i<=size;i++){
            for (int j=0;j<size-i;j++){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }*/

        /*for (int i=1; i<=size;i++){
            for (int j=1;j<=size-i;j++){
                System.out.print(" ");
            }

            for (int j=i;j>=1;j--){
                System.out.print(j);

            }
            for (int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }*/

        /*for (int i=1;i<=size;i++){
            for (int j=1;j<=size-i;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for (int j=2;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=size;i>=1;i--){
            for (int j=1;j<=size-i;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            *//*for (int j=2;j<=i;j++){
                System.out.print("* ");
            }*//*
            System.out.println();
        }*/
        System.out.println("factorial of "+size+" is :"+factorial(size));


    }
    public static int factorial(int size){
        /*int fact=1;
        for (int i=size; i>1;i--){
            fact=fact*i;
        }
        return fact;*/
        if(size==0)return 1;
        return size*factorial(size-1);
    }
}
