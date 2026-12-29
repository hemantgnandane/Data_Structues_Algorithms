class Solution {
    public String reverseWords(String s) {
        s = s.trim();

        String[] arr = s.split(" ");
        System.out.println(Arrays.toString(arr));
        if(arr.length==1) return arr[0];

        for (int i = 0; i < arr.length / 2; i++) {
            String a = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = a;
        }
        System.out.println(Arrays.toString(arr));
        String ans = "";
        System.out.println(arr[1]);
        for (int i = 0; i < arr.length; i++) {
           if(arr[i] != "") ans = ans + arr[i] + " ";
        }
        return ans.trim();
        
    }
}