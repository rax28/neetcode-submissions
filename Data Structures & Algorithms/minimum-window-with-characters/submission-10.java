class Solution {
    public String minWindow(String s, String t) 
    {   
        if(t=="") return "";
        if(t.length()>s.length()) return "";
        HashMap<Character,Integer> tt = new HashMap<>();
        HashMap<Character,Integer> ss = new HashMap<>();

        int l = 0;
        int r = 0;
        int min = Integer.MAX_VALUE;

        for(char c : t.toCharArray())
        {
            tt.put(c,tt.getOrDefault(c,0)+1);
        }

        int[] len = {-1,-1};
        int have=0;
        int need=tt.size();
        while(r<s.length())
        {
            char right = s.charAt(r);

            ss.put(right , ss.getOrDefault(right,0)+1);

            if(tt.containsKey(right)&& ss.get(right)==tt.get(right))
            {
                have++;
            }

            while(have==need)
            {
                char left  = s.charAt(l);
                
                if( min>r-l+1)
                {
                    min = Math.min(min,r-l+1);
                    len[0]=l;
                    len[1]=r;
                }


                ss.put(left,ss.get(left)-1);

                if(tt.containsKey(left)&& ss.get(left)<tt.get(left))
                {
                    have--;
                }
                l++;
            }
            r++;
        }
        return min ==Integer.MAX_VALUE ? "" : s.substring(len[0],len[1]+1);
    }
}
