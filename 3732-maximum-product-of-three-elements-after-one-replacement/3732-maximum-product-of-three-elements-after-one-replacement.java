class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;
        for(int i = 0;i<nums.length;i++){
            int n = (nums[i]<0)? nums[i]*-1 : nums[i];
            System.out.println(n);
            if(n>max1){
                max2 = max1;
                max1 = n;
            }
            else if(n>max2) max2 = n;
        }
        System.out.println(max1+ " "+max2);
        return max1*max2*(long)Math.pow(10,5);
    }
}