
class Father {
    void house() {
        System.out.println("Father owns a house");
    }
}

class Son extends Father {
    void bike() {
        System.out.println("Son owns a bike");
    }
}

class Daughter extends Father {
    void car() {
        System.out.println("Daughter owns a car");
    }
}

public class hierarchical_inheritance {
    public static void main(String[] args) {
        Son s = new Son();
        s.house();
        s.bike();

        Daughter d = new Daughter();
        d.house();
        d.car();
    }
}
