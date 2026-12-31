class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;
        int largest= 0;
        for(int i : piles){
            if(i >= largest) largest = i;
        }
        int low = 1;
        while(low <= largest){
            int midpoint = (low + largest) /2;
            long total = 0;
            for(int p: piles){
                total += Math.ceil((double) p / midpoint);
            }
            if(total <= h){
                min = midpoint;
                largest = midpoint -1;
            }else{
                low = midpoint +1;
            }
        }
        

        return min;      
    }
}
