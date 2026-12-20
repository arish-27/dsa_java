public class encapsulation{
  public static void main(String[] args){
    Human obj=new Human(12,"Arish");
    //obj.setName("Arish");
    //obj.setAge(12);
    System.out.println(obj.getName()+ ": "+ obj.getAge());
  }
}
class Human{
  private String name;
  private int age;
   public Human(int a, String n){
    age=a;
    name=n;
   }
  public void setName(String name){
    this.name=name;
  }
  public void setAge(int age){
    this.age=age;
  }
  public String getName(){
    return name;
  }
  public int getAge(){
    return age;
  }
}
 

