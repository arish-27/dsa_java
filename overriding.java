public class overriding { 
    public static void main(String[] args) {
        advcalc obj=new advcalc();
        obj.add(10,20);
           }
}
class calc{
    public void add(int a, int b){
        int c=a+b;
        System.out.println(c);
    }
     
}
class advcalc extends calc{
    @Override
    public void add(int a, int b){
        int c=a*b;
        System.out.println(c);
    }
    
    }

