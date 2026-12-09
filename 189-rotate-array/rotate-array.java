class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int l = 0,r = n-1;
        if(k>n){
            k%=n;
        }
        while(l<r){
            int temp = nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
        int l1 = 0 ,r1 = k-1;
        while(l1<r1){
            int temp = nums[l1];
            nums[l1]=nums[r1];
            nums[r1]=temp;
            l1++;
            r1--;
        }
        int l2 = k , r2 =n-1;
        while(l2<r2){
            int temp = nums[l2];
            nums[l2]=nums[r2];
            nums[r2]=temp;
            l2++;
            r2--;
        }
    }
}