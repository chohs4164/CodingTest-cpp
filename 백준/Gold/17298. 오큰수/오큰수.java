import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        Stack<Integer> stack = new Stack<Integer>();

        int A = Integer.parseInt(br.readLine());
        int[] NGE = new int[A + 1];

        for (int i = 1; i <= A; i++) {
            NGE[i] = -1;
        }

        StringTokenizer input = new StringTokenizer(br.readLine());
        int[] inputInt = new int[A];

        // 각 NGE를 찾고자 하는 숫자를 저장
        for (int i = 0; i < A; i++) {
            inputInt[i] = Integer.parseInt(input.nextToken());
        }

        // 이제 NGE 찾으러 떠남
        for (int i = 0; i < A; i++) {
            while (!stack.isEmpty() && inputInt[stack.peek()] < inputInt[i]) {
                int index = stack.pop();
                NGE[index + 1] = inputInt[i];
            }
            stack.push(i);
        }

        for (int i = 1; i <= A; i++) {
            sb.append(NGE[i]).append(" ");
        }
        System.out.println(sb);
    }
}