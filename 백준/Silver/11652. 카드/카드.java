import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        HashMap<Long, Integer> cardAndCount = new HashMap<>();
        int maxCount = 0;
        long answer = 0;
        for (int i = 0; i < N; i++) {
            long num = Long.parseLong(br.readLine());
            // 만약 기존에 없던 숫자 카드 라면
            if (!cardAndCount.containsKey(num))
                cardAndCount.put(num, 1);
                // 만약 기존에 있던 숫자 카드 라면
            else {
                int nowNum = cardAndCount.get(num);
                cardAndCount.put(num, ++nowNum);
            }
        }
        for (long key : cardAndCount.keySet()) {
            int count = cardAndCount.get(key);
            if (count > maxCount || count == maxCount && answer > key) {
                maxCount = count;
                answer = key;
            }
        }
        System.out.println(answer);
    }
}