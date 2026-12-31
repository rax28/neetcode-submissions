class Solution {
    public String minWindow(String s, String t) {
        if(s ==""||t=="") return "";
        int l = 0;
        int r = 0;

        HashMap<Character,Integer> tf = new HashMap<>();
        HashMap<Character, Integer> sf = new HashMap<>();

        int min = Integer.MAX_VALUE;
        int [] len = {-1,-1};
        for(char c : t.toCharArray())
        {
            tf.put(c,tf.getOrDefault(c,0)+1);
        }

        int need =tf.size();
        int have = 0;
        
        while(r<s.length())
        {   
            char right = s.charAt(r);
            sf.put(s.charAt(r),sf.getOrDefault(s.charAt(r),0)+1);
            
                if(tf.containsKey(right)&&(tf.get(right).equals(sf.get(right))))
                {
                have++;
                }

            while(have==need)
            {
                
                if(min>r-l+1)
                {
                    min = r-l+1;
                    len[0]=l;
                    len[1]=r;
                }
                char left = s.charAt(l);
                sf.put(left,sf.get(left)-1);

                if(tf.containsKey(left)&&(tf.get(left)>sf.get(left)))
                {
                have--;
                }
                l++;
            }
            r++;
        }

        return min == Integer.MAX_VALUE ? "" : s.substring(len[0],len[1]+1);  
    }
}