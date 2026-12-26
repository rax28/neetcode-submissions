class Solution {
    public int trap(int[] height) {
      int res =0;
      int l=0;
      int r=height.length-1;
      int maxl=height[l];
      int maxr=height[r];
      
      while(l<r)
      {
        if(maxl>maxr)
        {
            r--;
            maxr=Math.max(maxr,height[r]);
            int ar=maxr-height[r];
            if(ar>0)
            {
                res+=ar;
            }
        }
        else{
            l++;
            maxl=Math.max(maxl,height[l]);
            int arr=maxl-height[l];
            if(arr>0)
            {
                res+=arr;
            }
        }
      }
        return res;
    }
}