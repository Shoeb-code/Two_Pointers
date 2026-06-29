package Two_pointers;

public class removeDuplicate_26 {
    public static void main(String[] args) {
           int [] arr ={0,0,1,1,1,2,2,3,3,4};
    }
    public static int removeDuplicates(int[] nums) {

        int k=1;
        for(int i=1; i<nums.length; i++){
            // 0 0 0 0 0 1 2 2 2 2
            if( i< nums.length && nums[i-1]==nums[i]){
                continue;
            }
            // [1,1,2]
            else{
                nums[k]=nums[i];
                k++;
            }
        }
        return k;

    }
}
