package CollectionJava;

import java.util.HashSet;

public class IntersactionOf2AryWithHashset {
    public static void main(String[] args) {
        int a[] ={1,4,2,2,5};
        int b[] ={5,2,6,8,2};

        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<a.length;i++){
            set.add(a[i]);              //{1,4,2}
        }
        int count=0;
        for (int j=0;j<b.length;j++) {
            if (set.contains(b[j])) {
                count ++;
                System.out.println(b[j]+"-"+count);

                set.remove(b[j]);
            } else if (set.isEmpty()) {
                break;
            }
        }
    }
}
