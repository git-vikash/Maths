package Recusrion;

public class Recursion {
    public static void main(String[] args) {

        //printNumber(5);
        //System.out.println(sumOfNum(5));
        //System.out.println(factorial(5));
        //System.out.println(fibonaci(5));
        //System.out.println(isPowerOfTwo(3));
        //System.out.println(calcPow(3,3));
        //towerOfHanoi(3,"s","h","d");
        String str="abcdefafyhajko";
       // reverseStr(str,str.length());

       // occuranceOfElement(str,'a',0);
    }

   /* static int first=-1;
    static int last=-1;
    static void occuranceOfElement(String str,Character element,int lenght){

        if (lenght==str.length()) {
            System.out.println(first+"-"+last);
            return;
        }
            if (str.charAt(lenght) == element) {
                if (first == -1) {
                    first = lenght;
                    last = first;
                } else last = lenght;
            }
            occuranceOfElement(str, element, lenght + 1);


        *//*for (int i=0;i<lenght;i++){
            if (str.charAt(i)==element)
                if (first==-1) {
                    first=i;
                    last=first;
                }
                else last=i;
        }
        System.out.println(first+" - "+last);*//*
    }*/
    /*static void reverseStr(String str,int index){
        if(index>0) {
            System.out.print(str.charAt(index-1));
            reverseStr(str, index - 1);
        }
            return;
    }*/
    /*static void towerOfHanoi(int n,String s, String h, String d ){
        if (n==1) {
            System.out.println("transfer "+n+" from "+s+" to "+d);
            return;
        }

        towerOfHanoi(n-1,s,d,h);
        System.out.println("transfer "+n+" from "+s+" to "+d);
        towerOfHanoi(n-1,h,s,d);
    }*/
   /* static int calcPow(int x, int n){
        if (x==0) return 0;
        if (n==0) return 1;

        if (n%2==0) return calcPow(x,n/2)*calcPow(x,n/2);
        else return calcPow(x,n/2)*calcPow(x,n/2)*x;
    }*/




    /*static void printNumber(int a){
        if (a<0) return;
        System.out.print(a);
        printNumber(a-1);
    }*/

   /* static int sumOfNum(int n){
        if (n==0) return 0;
        return n+sumOfNum(--n);
    }*/

    /*static int recursiveFact(int a){
        if(a==1 || a==0) return 1;
        return a*recursiveFact(a-1);
    }*/

  /*  static int fibonaci(int a){
        if(a==0) {
            System.out.print(a);
            return 0;
        }

        return a+fibonaci(--a);

    }*/

    /*public static boolean isPowerOfTwo(int n) {

        if (n<=0) return false;
        else if(n==1) return true;
        else {
            while(n%2==0){
                n=n/2;
            }
            if (n==1) return true;
            else return false;
        }
    }*/
}
