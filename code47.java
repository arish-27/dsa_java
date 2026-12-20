public class code47{
    public static void main(String[] args){
        int a=23;
        int b=12345;
        String s=String.valueOf(a);
        String t=String.valueOf(b);
        int i=0;
        int j=0;
        while(i<t.length() && j<s.length()){
            if(s.charAt(j)!=t.charAt(i)){
                i++;
            }else{
                int k=i;
                if(t.charAt(k)==s.charAt(j)){
                    k++;
                    j++;
                }
                if(s.length()==j){
                    System.out.println("found");
                    return;
                }
            }
        }
        System.out.println("not found");
    }
}