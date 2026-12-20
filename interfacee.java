public class interfacee{
    public static void main(String[] args){
        programmer p=new programmer();
        p.java();
        p.python();
        p.chash();
        E c=new E();
        c.aa();
        c.bb();
        c.cc();
        c.dd();
    }
}
abstract class programming{
    abstract void java();
    void python(){
        System.out.println("im python programmer");
    }
}
class programmer extends programming{
    void java(){
        System.out.println("print java");
    }
    void chash(){
        System.out.println("print chash");
    }
}
interface A{
    void aa();
    void bb();
    void cc();
    void dd();
}
abstract class B implements A{
    public void aa(){
        System.out.println("aa is implemented");
    }
    public void bb(){
        System.out.println("bb is implemented");
    }
}
abstract class D extends B{
    public void cc(){
        System.out.println("cc is implemented");
    }
}
class E extends D{
    public void dd(){
        System.out.println("dd is implemented");
    }
}