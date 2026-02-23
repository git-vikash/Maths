package Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int[] ary={9,1,0,5,2,8};
        int smallest=0;

        for (int i=0;i<ary.length;i++){
            smallest=i;
            for (int j=i+1;j<ary.length;j++){
                if (ary[smallest]>ary[j]){
                    smallest=j;
                }
            }
            int temp=ary[smallest];
            ary[smallest]=ary[i];
            ary[i]=temp;
        }
        for (int i=0;i<ary.length;i++){
            System.out.print(ary[i]);
        }
    }
}
