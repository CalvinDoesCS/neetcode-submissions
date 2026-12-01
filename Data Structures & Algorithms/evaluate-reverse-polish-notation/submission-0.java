class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                // Pop two operands
                int val2 = stack.pop();
                int val1 = stack.pop();
                
                // Apply the operator
                int result = 0;
                switch (token) {
                    case "+":
                        result = val1 + val2;
                        break;
                    case "-":
                        result = val1 - val2;
                        break;
                    case "*":
                        result = val1 * val2;
                        break;
                    case "/":
                        result = val1 / val2;
                        break;
                }
                
                // Push the result back to the stack
                stack.push(result);
            } else {
                // Push the operand to the stack
                stack.push(Integer.parseInt(token));
            }
        }
        
        // The final result is on the top of the stack
        return stack.pop();
    }
}
