import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Stack<Character> stack = new Stack<>();

        int answer = 0;
        String input = br.readLine();
        for (int i = 0; i < input.length(); i++) {
            char now = input.charAt(i);
            switch (now) {
                case '(':
                    char next = input.charAt(i + 1);
                    // 레이저인 경우
                    if (next == ')') {
                        answer += stack.size();
                        i++;
                    }
                    // 그냥 '(' 인 경우
                    else
                        stack.push(now);
                    break;
                case ')':
                    stack.pop();
                    answer++;
                    break;
            }
        }
        System.out.println(answer);
    }
}