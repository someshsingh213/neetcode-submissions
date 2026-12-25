class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        for(int i = 0; i<tokens.length; i++){
            String item = tokens[i];
            if(item.equals("+")  || item.equals("-") || item.equals("*") || item.equals("/")) {
                int num2 = s.pop();
                int num1 = s.pop();
                if(item.equals("+")){
                    s.push(num1+num2);
                } else if(item.equals("-")){
                    s.push(num1-num2);
                } else if(item.equals("*")){
                    s.push(num1*num2);
                } else {
                    s.push(num1/num2);
                }
            } else {
                s.push(Integer.parseInt(item));
            }
        }

        return s.pop();
        
        
    }
}
