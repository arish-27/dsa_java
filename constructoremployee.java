public class constructoremployee {
    int id;
    String name;
    int salary;
    constructoremployee(int id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;

    }
    void display(){
        System.out.println("id: " + id + ","+"name: "+name + ","+"salary: "+salary);
        
    }
    public static void main(String[] args){
        constructoremployee e1 = new constructoremployee(101, "Arish", 50000);
        constructoremployee e2 = new constructoremployee(102, "jishnu", 60000);
        constructoremployee e3 = new constructoremployee(103, "kabilan", 70000);
        e1.display();
        e2.display();
        e3.display();
    }
}
