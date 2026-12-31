class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;
        int largest= 0;
        for(int i : piles){
            if(i >= largest) largest = i;
        }
        int low = 1;
        while(low <= largest){
            int k = (low + largest) /2;
            long total = 0;
            for(int p: piles){
                total += Math.ceil((double) p / k);
            }
            if(total <= h){
                min = k;
                largest = k -1;
            }else{
                low = k +1;
            }
        }
        

        return min;      
    }
}
