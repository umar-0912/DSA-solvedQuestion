import java.util.Arrays;

class Solution {

    public int lb(int nums[], int l, int h, int target){
        if(l>h){
            return -1;
        }
        if(l==h) return nums[l]==target?l:-1;

        int mid = l + (h-l)/2;

        if(nums[mid] >= target){
            return lb(nums, l, mid, target);
        }else{
            return lb(nums, mid+1, h, target);
        }
    }

    public int ub(int[] nums, int l, int h, int target){
        if(l>h) return -1;

        if(l==h) return nums[l]==target?l:-1;

        int mid = (l+h)/2 + (l+h)%2;

        if(nums[mid] <= target) {
            return ub(nums, mid, h, target);
        }else{
            return ub(nums, l, mid-1, target);
        }
    }

    public int[] searchRange(int[] nums, int target) {
        int lbIndex = lb(nums,0,nums.length-1,target);
        int ubIndex = ub(nums,0,nums.length-1,target);

        return new int[]{lbIndex, ubIndex};
    }

    // Main method added
    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] nums = {1,2,3,3,3,4,5};
        int target = 3;

        int[] result = sol.searchRange(nums, target);

        System.out.println("Lower Bound Index: " + result[0]);
        System.out.println("Upper Bound Index: " + result[1]);
        System.out.println("Range: " + Arrays.toString(result));
    }
}