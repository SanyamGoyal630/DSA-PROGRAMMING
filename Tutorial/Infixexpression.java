import java.util.Stack;

public class Infixexpression {
    public static void main(String[] args) {
        Stack<Integer> val = new Stack<>();
        Stack<Character> ope = new Stack<>();
        String str = "9-5+3*4/6";
        int n = str.length();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                val.push(ascii - 48);
            } else if (ope.size() == 0)
                ope.push(ch);
            else {
                if (ch == '+' || ch == '-') {
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if (ope.peek() == '-')
                        val.push(v1 - v2);
                    if (ope.peek() == '+')
                        val.push(v1 + v2);
                    if (ope.peek() == '*')
                        val.push(v1 * v2);
                    if (ope.peek() == '/')
                        val.push(v1 / v2);
                    ope.pop();
                    ope.push(ch);
                }
                if (ch == '*' || ch == '/') {
                    if (ope.peek() == '*' || ope.peek() == '/') {
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (ope.peek() == '*')
                            val.push(v1 * v2);
                        if (ope.peek() == '/')
                            val.push(v1 / v2);
                        ope.pop();
                        ope.push(ch);
                    } else
                        ope.push(ch);
                }
            }
        }
        while (val.size() > 1) {
            int v2 = val.pop();
            int v1 = val.pop();
            if (ope.peek() == '-')
                val.push(v1 - v2);
            if (ope.peek() == '+')
                val.push(v1 + v2);
            if (ope.peek() == '*')
                val.push(v1 * v2);
            if (ope.peek() == '/')
                val.push(v1 / v2);
            ope.pop();
        }
        System.out.println(val.peek());
    }
}