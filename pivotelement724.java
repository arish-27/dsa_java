public class pivotelement724 {
    public static void main(String[] args) {
        int nums[]={1,7,3,6,5,6};  
        System.out.println(sub(nums));
    }
    public static int sub(int nums[]){
        int total=0;
        int leftsum=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            total-=nums[i];
            if(leftsum==total){
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}
