class Solution {
    public int leastInterval(char[] task, int n) {
        HashMap<Character, Integer> hash = new HashMap<>();

        for(int i = 0; i<task.length; i++){
            hash.put(task[i], hash.getOrDefault(task[i], 0) + 1);
        }

        int max = Collections.max(hash.values());

int freq = 0;

for(int val : hash.values()){
    if(val == max){
        freq++;
    }
}
        System.out.println(max + " " + freq);
        return Math.max(task.length, ((n+1)*(max - 1)) + freq);
    }
}