class Solution {
    public boolean canConstruct(String note, String mag) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i<note.length(); i++){
            char c = note.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(int i = 0; i<mag.length(); i++){
            char c = mag.charAt(i);
            if(map.containsKey(c)){
                map.put(c, map.get(c)-1);
                if(map.get(c)==0) map.remove(c);
            }
            
        }

        if(map.size() == 0) return true;
        else return false;
    }
}