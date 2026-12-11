class Solution {

    public String encode(List<String> strs)
    {
        StringBuilder a = new StringBuilder();

        for( String s:strs)
        {
            a.append(s.length()+"#"+s);
        }

        return new String(a);
    
    }

    public List<String> decode(String str)
     {
        List<String> res = new ArrayList<>();

        int i =0;
        int j= 0;
        while(i<str.length()&&j<str.length())
        {
            while(Character.isLetterOrDigit(str.charAt(j)))
            {
                j++;
            }

            int length = Integer.parseInt(str.substring(i,j));
            i=j+1;
            j=i;

            StringBuilder t = new StringBuilder();
            for(int c =0; c<length; c++)
            {
                t.append(str.charAt(j));
                j++;
                
            }
            res.add(new String(t));
            i=j;

        }
       return res;

    }
}
