class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int l=0;
        int r =0;
        int maxfreq=0;
        int res=0;
        while(r<s.length())
        {
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            maxfreq = Math.max(maxfreq,map.get(s.charAt(r)));


            int length = r-l+1;
            while((length)-maxfreq  >k&&l<r)
            {
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                l++;
                length = r-l+1;
            }

            res = Math.max(res,length);
            r++;
        }

        return res;
    }
}
