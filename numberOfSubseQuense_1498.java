package Two_pointers;

import java.util.Arrays;

public class numberOfSubseQuense_1498 {
     static  int M=1000000007;
    public static void main(String[] args) {
        int [] nums = {2,3,3,4,6,7};
        int target=12;
        int ans =numSubseq(nums,target);
        System.out.println(ans);
    }
    public static int numSubseq(int[] nums, int target) {
        int n= nums.length ;
        Arrays.sort(nums);

        // precomputing power
        int [] pow= new int [n];
        pow[0]=1;
        for(int i=1; i<n; i++){
            pow[i]=(pow[i-1]*2)%M;
        }

        int l=0; int r=n-1;
        int result=0;
        while(l<=r){
            if(nums[l]+nums[r]<=target){
                int diff=r-l;
                result= (result + pow[diff])%M;
                l++;
            }
            else{
                r--;
            }
        }
        return result;
    }
}
