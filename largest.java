class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack <Integer> Stack=new Stack<>();
        int n=heights.length;
        int maxarea=0;
        for(int i=0;i<=n;i++){
            int currentheights=(i==n)?0:heights[i];
        
        while(!Stack.isEmpty()&&currentheights<heights[Stack.peek()]){
            int height=heights[Stack.pop()];
            int width=Stack.isEmpty()?i:i-Stack.peek()-1;
            maxarea=Math.max(maxarea,height*width);
        }
        Stack.push(i);
        }
        return maxarea;
    }
}
