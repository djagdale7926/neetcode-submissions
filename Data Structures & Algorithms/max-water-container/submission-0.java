class Solution {
    public int maxArea(int[] heights) {
        int s=0;
        int e=heights.length-1;
        int max=0;
        while(s<e){
            int width=e-s;
            int height=Math.min(heights[e], heights[s]);
            int area=height*width;
            max=Math.max(area, max);

            if(heights[s]<heights[e]){
                s++;
            }else{
                e--;
            }
        }
        return max;
    }
}
