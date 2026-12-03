class Solution {
    public int evalRPN(String[] tokens) {
        ArrayList<Integer> numbers = new ArrayList<>();
        int res=0;
        int num2,num1;
        for(int i=0;i<tokens.length;i++){
             switch(tokens[i]){
                case "+":
                num2=numbers.removeLast();
                num1=numbers.removeLast();
                res=num1+num2;
                numbers.add(res);
                break;
                
                case "-":
                num2=numbers.removeLast();
                num1=numbers.removeLast();
                res=num1-num2;
                numbers.add(res);
                break;
                case "*":
                num2=numbers.removeLast();
                num1=numbers.removeLast();
                res=num1*num2;
                numbers.add(res);
                break;

                case "/":
                num2=numbers.removeLast();
                num1=numbers.removeLast();
                res=num1/num2;
                numbers.add(res);
                break;
                default:numbers.add(Integer.parseInt(tokens[i]));
             }  

        }
        for(int i : numbers){
            System.out.println(i);
        }
        return numbers.removeLast();
        
    }
}