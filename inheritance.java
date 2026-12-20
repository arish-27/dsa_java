public class inheritance {
    
    public static void main(String[] args){ 
        advcalc obj=new advcalc();
        obj.add(10,20);
        obj.sub(100,20);
        obj.mul(2,3);
        obj.div(15,4);
           }
}
class calc{
    public void add(int a, int b){
        int c=a+b;
        System.out.println(c);
    }
     public void sub(int a, int b){
         int c=a-b;
        System.out.println(c);
    }
}
class advcalc extends calc{
    public void mul(int a, int b){
        int c=a*b;
        System.out.println(c);
    }
    public void div(int a, int b){
        int c=a/b;
        System.out.println(c);
    }
}
