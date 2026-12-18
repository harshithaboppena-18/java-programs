package week5;
class mat{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        mat obj=new mat();
        int res1=obj.add(10,20);
        int res2=obj.add(10,20,30);
        System.out.println(res1);
        System.out.println(res2);

        /*
        Polymorphism-2 types
        CompileTime polymorphism (method overloading)
        Runtime polymorphism (method overriding)
         */
    }
}
