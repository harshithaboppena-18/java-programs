package week5;

class ManishaDad{
    void laddu(){
        System.out.println("ManishaDad won");
    }
    class Manisha extends ManishaDad{

    }

}
public class RuntimePolymorphismex {
    public static void main(String[] args) {
        //ManishaDad obj1=new ManishaDad();
        //Manisha obj2=new Manisha();
        ManishaDad obj = new Manisha();
    }
}
