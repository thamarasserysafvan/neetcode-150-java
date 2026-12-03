class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // int left=0;
        // ArrayDeque<Integer> dq=new ArrayDeque<>();
        // int[] output=new int[temperatures.length];
        // int days=0;
        // while(left<temperatures.length){
        //     if((left+days)>=temperatures.length){
        //         output[left]=0;
        //         left++;
        //         days=0;            }
        //     else if(temperatures[left]<temperatures[left+days]){
        //        output[left]=days;
        //        left++;
        //        days=0;
        //     }else{
        //          days++;
        //     }
        // }
        // return output;
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Stores indices in decreasing temperature order

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }

        return answer;
    }
}