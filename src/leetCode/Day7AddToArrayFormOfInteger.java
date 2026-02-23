package leetCode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Day7AddToArrayFormOfInteger {
    public static void main(String[] args) {
        /*Solution sol=new Solution();
        int[] num={2,3};

        System.out.println(sol.addToArrayForm(num,197));*/
        /*Solution1 sol=new Solution1();
        int[] ary={3,2,2,3};
        System.out.println(sol.removeElement(ary,3).toString());*/

        Solution2 sol=new Solution2();
        int[] ary={20,100,10,12,5,13};
        System.out.println(sol.increasingTriplet(ary));
    }
}

class Solution2 {
    public boolean increasingTriplet(int[] nums) {
        boolean flag=false;
        for(int i=0;i<nums.length-2;i++){

            if((nums[i]<nums[i+1]) && (nums[i+1]<nums[i+2])){
                flag=true;
            }
        }
        return flag;
    }
}
class Solution1 {
    public int[] removeElement(int[] nums, int val) {
        int updatedNums[]=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++){
            int a=nums[i];
            if(a==val){
                updatedNums[j]=nums[i];
                j++;
            }
        }
        return updatedNums;
    }
}

class Solution{
    public List<Integer> addToArrayForm(int[] num,int k){
        List<Integer> ary=new ArrayList<>();
        int i=num.length-1;
        int carry=0;

        while(i>=0 || k>0){
            int sum=0;
            int numValue=0;
            int digit=0;
            if (i >= 0) {
                numValue=num[i];
            }
            sum=numValue+(k%10)+carry;
            k=k/10;
            digit=sum%10;
            carry=sum/10;
            ary.add(digit);
            i--;
        }

        Collections.reverse(ary);
        return ary;
    }


}