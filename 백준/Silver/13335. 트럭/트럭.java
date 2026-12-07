import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int leadTime = 0; // 총 소요시간
        int sum = 0; // 다리에 올라간 트럭의 무게 합
        int count = 0; // 진입한 트럭 수
        int exitCount = 0; // 통과한 트럭 수

        StringTokenizer st;
        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); // 다리를 건너야 하는 트럭의 수
        int w = Integer.parseInt(st.nextToken()); // 다리의 길이
        int L = Integer.parseInt(st.nextToken()); // 다리의 최대하중
        int[] truck = new int[n];
        Queue<Integer> bridge = new ArrayDeque<Integer>(w);

        for (int i = 0; i < w; i++) {
            bridge.offer(0);
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            truck[i] = Integer.parseInt(st.nextToken());
        }
        int firstElement; // 맨 앞 트럭
        int nextElement; // 새로 들어올 트럭
        // 자 다리를 지나가 봅시다
        while (exitCount != n) {
            // 통과시켜
            firstElement = bridge.poll();
            sum -= firstElement;
            if(firstElement!=0) {
                exitCount++;
            }
            if(count < n) {
                nextElement = truck[count];
                if (sum + nextElement <= L) { // 현재 무게가 괜찮은 경우
                    bridge.offer(nextElement);
                    sum += nextElement;
                    count++;
                } else { // 괜찮지 않은 경우
                    bridge.offer(0);
                }
            }else{
                bridge.offer(0);
            }
            leadTime++;
        }
        System.out.println(leadTime);
    }
}
