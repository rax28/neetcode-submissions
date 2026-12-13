class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       List<Integer>[]freq = new List[nums.length+1];
       HashMap<Integer,Integer>map= new HashMap<>();

       for(int i =0;i<freq.length;i++)
       {
            freq[i]= new ArrayList<Integer>();
       }

       for(int n:nums)
       {
            map.put(n,map.getOrDefault(n,0)+1);
       }

       for(Map.Entry<Integer,Integer> entry:map.entrySet())
       {
            freq[entry.getValue()].add(entry.getKey());
       }

        int[]res=new int[k];
       for(int i=nums.length;i>0&&k>0;i--)
       {
            for(int n:freq[i])
            {
                res[k-1]=n;
                k--;
            }
       }
       return res;
    }
}
