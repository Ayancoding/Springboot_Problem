import java.util.Stack;

public class Main {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);

            } else {
                stack.pop();

                // Step 6: Check if stack is empty
                if (stack.isEmpty()) {
                    stack.push(i);

                } else {

                    // Step 7: Calculate valid length
                    maxLength = Math.max(
                        maxLength,
                        i - stack.peek()
                    );
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        System.out.println(longestValidParentheses("(()"));    // Output: 2
        System.out.println(longestValidParentheses(")()())")); // Output: 4
        System.out.println(longestValidParentheses(""));       // Output: 0
    }
}
