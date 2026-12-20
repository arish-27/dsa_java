

class trycache {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try
        {
            System.out.println(a/b);    
        }
        catch(Exception e){
            System.out.println("give the right input");
        }
        finally{
             System.out.println("ok");
        }
        
    }
}