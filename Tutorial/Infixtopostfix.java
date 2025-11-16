import java.util.Stack;

public class Infixtopostfix {
    public static void main(String[] args) {
        Stack<String> val = new Stack<>();
        Stack<Character> ope = new Stack<>();
        String s = "9-(5+3)*4/6;";
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 48 && ascii <= 57) {
                val.push("" + ch);
            } else if (ope.size() == 0 || ch == '(' || ope.peek() == '(') {
                ope.push(ch);
            } else if (ch == ')') {
                while (ope.peek() != '(') {
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = ope.pop();
                    String ans = v1 + v2 + o;
                    val.push(ans);
                }
                ope.pop();
            } else {
                if (ch == '+' || ch == '-') {
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = ope.pop();
                    String ans = v1 + v2 + o;
                    val.push(ans);
                    ope.push(ch);
                }
                if (ch == '*' || ch == '/') {
                    if (ope.peek() == '*' || ope.peek() == '/') {
                        String v2 = val.pop();
                        String v1 = val.pop();
                        char o = ope.pop();
                        String ans = v1 + v2 + o;
                        val.push(ans);
                        ope.push(ch);
                    } else {
                        ope.push(ch);
                    }
                }
            }
        }
        while (val.size() > 1) {
            String v2 = val.pop();
            String v1 = val.pop();
            char o = ope.pop();
            String ans = v1 + v2 + o;
            val.push(ans);
        }
        System.out.println(val.peek());
    }
}
