    
public class constructoroverloading {

    String name;
    int age;

    // Constructor 1: No parameters
    constructoroverloading() {
        name = "Unknown";
        age = 0;
    }

    // Constructor 2: One parameter
    constructoroverloading(String n) {
        name = n;
        age = 18;
    }

    // Constructor 3: Two parameters
    constructoroverloading(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {

        constructoroverloading s1 = new constructoroverloading();
        constructoroverloading s2 = new constructoroverloading("Arish");
        constructoroverloading s3 = new constructoroverloading("Rahul", 22);

        s1.display();
        s2.display();
        s3.display();
    }
}
    

