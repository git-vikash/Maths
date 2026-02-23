package CollectionJava;

import java.util.HashSet;
import java.util.Iterator;

public class UnionWithHashset {
    public static void main(String[] args) {
        int a[] ={1,4,2,5,3,6,3,6,0};
        int b[] ={5,2,6,8,2,7,9,0,1};

        HashSet<Integer> hash=new HashSet<>();
        for (int i=0;i<a.length;i++){
            hash.add(a[i]);
        }
        for (int i=0;i<b.length;i++){
            hash.add(b[i]);
        }

        Iterator  itr= hash.iterator();

        while(itr.hasNext()){
            System.out.print(itr.next()+"-");
        }
    }
}
