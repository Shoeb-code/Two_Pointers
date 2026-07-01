package Two_pointers;
import java.util.Arrays;

public class minimizeMaximumPairSum_1877 {
    public static void main(String[] args) {
        int [] nums={3,5,4,2,4,6};
        int ans = minPairSum(nums);
    }
    public static int minPairSum(int[] nums) {
        Arrays.sort(nums);
        // 2 3 3 5
        // 2 3 4 4 5 6
        int i=0; int j=nums.length-1;
        int maxSum=Integer.MIN_VALUE;

        while(i<j){
            maxSum= Math.max(maxSum,nums[i]+nums[j]);
            i++;
            j--;
        }
        return maxSum;

    }
}
