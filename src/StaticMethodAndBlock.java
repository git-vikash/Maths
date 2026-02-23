class  A{
    static int i=1000;

    static{
        System.out.println(i);
        i=i-- - --i;
        System.out.println("inside A static:"+i);
    }

    {System.out.println(i);
        i=i++ + ++i;
        System.out.println("inside A block:"+i);
    }
}

class B extends A{
    static {System.out.println(i);
        i=--i - i--;
        System.out.println("inside B static:"+i);
    }

    {System.out.println(i);
        i=++i + i++;
        System.out.println("inside B block:"+i);
    }
}
public class StaticMethodAndBlock {
    public static void main(String[] args) {
        B b=new B();
        System.out.println(b.i);
    }
}
