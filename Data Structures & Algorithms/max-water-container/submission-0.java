class Solution {
    public int maxArea(int[] heights) {
        int maxarea=0;
        int left=0,right=heights.length-1;
        while(left<right){
            int height=Math.min(heights[left],heights[right]);
            maxarea=Math.max(maxarea,height*(right-left));
            if(heights[left]<=heights[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxarea;
    }
}
