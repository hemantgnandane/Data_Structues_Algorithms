class Solution {
    public List<String> letterCombinations(String digits) {
        HashMap<Integer, ArrayList<Character>> hash = new HashMap<>();

        hash.put(2, new ArrayList<>(Arrays.asList('a', 'b', 'c')));
        hash.put(3, new ArrayList<>(Arrays.asList('d', 'e', 'f')));
        hash.put(4, new ArrayList<>(Arrays.asList('g', 'h', 'i')));
        hash.put(5, new ArrayList<>(Arrays.asList('j', 'k', 'l')));
        hash.put(6, new ArrayList<>(Arrays.asList('m', 'n', 'o')));
        hash.put(7, new ArrayList<>(Arrays.asList('p', 'q', 'r', 's')));
        hash.put(8, new ArrayList<>(Arrays.asList('t', 'u', 'v')));
        hash.put(9, new ArrayList<>(Arrays.asList('w', 'x', 'y', 'z')));

        // System.out.println(hash);
        List<String> list = new ArrayList<>();
        solve(list, hash, 0, "", digits);

        return list;
    }

    public void solve(List<String> list, HashMap<Integer, ArrayList<Character>> hash, int start, String str, String digit){
        if(start == digit.length()) list.add(str);
        if(start>=digit.length()) return;

        
            int c = digit.charAt(start) - '0';

            for(Character ch: hash.get(c)){
                String s = new String(str);
                s = s + ch;
                solve(list, hash, start + 1, s, digit);
                s = str;
               }
        

    }
}