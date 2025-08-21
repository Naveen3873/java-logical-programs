import java.util.Stack;

class ValidParanthese {

    public static void main(String args[]) {
        System.out.println(isValid(""));
    }
    
    public static boolean isValid(String text) {
        Stack<Character> stack = new Stack<>();
        for(char c: text.toCharArray()) {
            if(c == '(') stack.push(')');
            else if(c == '{') stack.push('}');
            else if(c == '[') stack.push(']');
            else if(stack.isEmpty() || stack.pop() != c) return false;
            System.out.println(stack.toString());
        }
        return stack.isEmpty();
    }
}