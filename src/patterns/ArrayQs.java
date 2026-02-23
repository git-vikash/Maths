package patterns;

import java.util.Scanner;

public class ArrayQs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array row, column size:");
        int rSize=sc.nextInt();
        int cSize= sc.nextInt();

        /*int array[]=new int[rSize];

        System.out.printf("Enter values.");
        int i=0;
        while (rSize>i){
            array[i]= sc.nextInt();
            i++;
        }

        System.out.print("Enter number to search:");
        int search= sc.nextInt();


        while (rSize>0){
            int j=array[rSize-1];
            if (search==j){
                System.out.println(rSize-1);
            }
            rSize--;
        }*/

        int twoD[][]=new int[rSize][cSize];

        System.out.print("Enter elements:");
        for (int i=0;i<rSize;i++){
            for (int j=0;j<cSize;j++){
                twoD[i][j]= sc.nextInt();
            }
        }

        System.out.println("Find number:");
        int find= sc.nextInt();

        for (int i=0;i<rSize;i++){
            for (int j=0;j<cSize;j++){
                if (twoD[i][j]==find){
                    System.out.println(i+"-"+j);
                }
            }
        }
    }
}
