package Sorting;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[]={4,1,6,5,8,0};

        for (int i=0; i<arr.length;i++){
            for (int j=0;j< arr.length-i-1;j++){ //{1,4,6,5,8,0}
                if (arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }

    }
}
