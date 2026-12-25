class Solution {
    public boolean lemonadeChange(int[] bills) {
        // Arrays.sort(bills);
        int cost = 0;
        int[] arr = new int[3];
        System.out.println(Arrays.toString(bills));

        for(int i = 0; i<bills.length; i++){
            
           for(int j = 0; j< 3; j++) if(arr[j]<0) return false;

           if(bills[i] == 5) arr[0]++;

           else if(bills[i] == 10){
            arr[0]--;
            arr[1]++;
           } 

           else if(bills[i] == 20){
            if(arr[1]>0){
            arr[0]--;
            arr[1]--;}
            else arr[0] = arr[0] - 3;
            arr[2]++;
           }
            System.out.println(Arrays.toString(arr));
        }
        System.out.println(Arrays.toString(arr));
        // System.out.println(cost);
        for(int j = 0; j< 3; j++) if(arr[j]<0) return false;
        return true;
    }
}