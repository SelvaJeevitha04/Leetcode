class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int n = temperatures.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            if(stack.empty()){
                stack.push(i);
            }
            else{
                while(!stack.empty() && temperatures[stack.peek()]<temperatures[i]){
                    int curr = stack.pop();
                    res[curr]=i-curr;
                }
                stack.push(i);
                if(!stack.empty() &&temperatures[stack.peek()]>=temperatures[i]){
                    stack.push(i);
                }
            }
        }
        return res;
    }
}