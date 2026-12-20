public class overloading {
    public static void main(String[] args) {
        calc.add(10,20);
        calc.add(10,20,30);
    }
    
}
class calc{
    public static void add(int a, int b){
        int c=a+b;
        System.out.println(c);
    }
     public static void add(int a, int b,int d){
        int c=a+b+d;
        System.out.println(c);
    }
}