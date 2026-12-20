public class abstraction {
    public static void main(String[] args){
        tata obj=new tata();
        obj.playmusic();
        obj.gear();
        obj.music();
    }
}
abstract class car{
    public abstract void playmusic();
    public abstract void music();
    public void gear(){
        System.out.println("gear");
    }
}
class tata extends car{
        @Override
    public void playmusic(){
        System.out.println("playmusic");
    }
    @Override
    public void music(){
        System.out.println("music");
    }
}


