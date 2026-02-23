package patterns;

import java.util.Scanner;

public class Questions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       // System.out.println("Enter ");

        int a=10,b=4,c=6;
       // System.out.println(findAverage(a,b,c));
       // System.out.println(sumOfOddNnumbers(3));
       // System.out.println(greater(3,3));
       // System.out.println(circum(7));
       // infiniteLoop();
        fibinaci(6);

        /*int posCount=0,negCount=0,zeros=0,input=0;
        boolean decide=false;
        do {

            System.out.println("Enter number:");
            input=sc.nextInt();

            if(input>0)posCount++;
            else if(input<0)negCount++;
            else zeros++;

            System.out.println("Want to add more number ? 1/0 :");
            decide=sc.nextInt()==1?true:false;
            if (!decide) System.out.println("pos count:"+posCount+" neg count:"+negCount+" zeros:"+zeros);
        }while(decide);*/

    }
   /* public static double findAverage(double a,double b,double c){
        return (a+b+c)/3;
    }*/

    /*public static double sumOfOddNnumbers(int n){
        int sum=0;
        for (int i=0;i<=n;i++){
            if (i%2 != 0) sum=sum+i;
        }
        return sum;
    }*/

    /*public static int greater(int a, int b){
        if(a==b)return 0;
        return a>b?a:b;
    }*/

    /*public static double circum(double a){
        return (a*2*22)/7;
    }*/

    /*public static void infiniteLoop(){
        do {
            System.out.println("do infinite loop.........");
        }while (true);
    }*/
    public static void fibinaci(int n){
            if (n<1) System.out.println("invalid number");
            else if (n == 1) System.out.println("0");
            else if (n == 2) System.out.println("0 1");
            else {
                System.out.print("0 1 ");
                findFibo(n,0,1);
            }
    }
    static void findFibo(int n,int a, int b){
        int sum=0,temp=0;
        temp=a+b;
        a=b;
        b=temp;
        System.out.print(temp+" ");

        if (n>3) {
            findFibo(n - 1, a, b);
        }

        /*for (int i=2;i<=n;i++){
            temp=a+b;
            a=b;
            b=temp;
            System.out.print(temp+" ");
        }*/
    }
}
