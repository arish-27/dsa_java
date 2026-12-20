

public class Constructor {
    int rollno;
    String name;
   public Constructor(String name, int rollno)
   {
        this.name=name;
        this.rollno=rollno;
         System.out.println("this is a constructor");
    }
    public void method(int s, String a){
        name=a;
        rollno=s;
    }
    public static void main(String[] args){
        Constructor obj = new Constructor("arish", 27);
        Animal a=new Animal();
        a.tiger();
        obj.method(27,"arish");
        System.out.println(obj.name);
        System.out.println(obj.rollno);
        
    }  
}

class Animal
        {
            public  Animal()
            {
                System.out.println("constructor called");
            }  
    public void tiger(){
        System.out.println("tiger");
    }
}