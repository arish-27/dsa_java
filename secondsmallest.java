public class secondsmallest {
    public static void main(String[] args) {
        int arr[] = {3, 4, 2, 6, 7, 9};
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
            for (int value : arr) {
                if (value < first) {
                second = first;
                first = value;
            } 
            else if (value > first && value < second) {
                second = value;
            }
        }
        System.out.println(second);
    }


}
