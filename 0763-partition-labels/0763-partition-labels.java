class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> list = new ArrayList<Integer>();
        int l = 0; 
        int r = 0;
        int prev = 0;

        int start = 0;
        while(prev<s.length()){

            char c = s.charAt(l);
            r = s.lastIndexOf(c);
            if(r>prev) prev = r;
           

            if(l == prev){ list.add(prev - start+1);
            start = prev+1;
            l = prev+1;
            prev = l;
        }
            else  l++;
        }

        return list;
    }
}