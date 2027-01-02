class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length-1;
        int area = 0;
        while(start <= end){
            int h1 = heights[start];
            int h2 = heights[end];
            int distance = end - start;
            int size = Math.min(h1,h2);
            int a = distance * size;
            area = Math.max(a,area);
            if(h1 >h2){
                end--;
            }else{
                start++;
            }

        }
        return area;
    }
}
