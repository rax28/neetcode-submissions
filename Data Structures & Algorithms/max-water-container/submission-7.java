class Solution {
    public int maxArea(int[] nums) {
        int res=0;
        int l=0,r=nums.length-1;
        while(l<r)
        {
            int minh= Math.min(nums[l],nums[r]);
            int area = minh*(r-l);
            System.out.print(area);
            res=Math.max(area,res);
            if(minh==nums[l])
            {
                l++;
            }
            else{
                r--;
            }
        }

        return res;
    }
}
