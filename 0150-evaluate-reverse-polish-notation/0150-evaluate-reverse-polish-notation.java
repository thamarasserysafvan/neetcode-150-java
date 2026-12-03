class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> numbers = new ArrayDeque<>();
        int res=0;
        int num2,num1;
        for(int i=0;i<tokens.length;i++){
             switch(tokens[i]){
                case "+":
                num2=numbers.pop();
                num1=numbers.pop();
                res=num1+num2;
                numbers.push(res);
                break;
                
                case "-":
                num2=numbers.pop();
                num1=numbers.pop();
                res=num1-num2;
                numbers.push(res);
                break;
                case "*":
                num2=numbers.pop();
                num1=numbers.pop();
                res=num1*num2;
                numbers.push(res);
                break;

                case "/":
                num2=numbers.pop();
                num1=numbers.pop();
                res=num1/num2;
                numbers.push(res);
                break;
                default:numbers.push(Integer.parseInt(tokens[i]));
             }  

        }
      
        return numbers.pop();
        
    }
}