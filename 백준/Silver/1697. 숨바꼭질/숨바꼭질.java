// TIL: 위치를 정점, 세 가지 이동(-1, +1, *2)을 간선으로 보면 BFS로 최단 시간을 구할 수 있다
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    static int[] count = new int[100001];
    static boolean[] visited = new boolean[100001];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        bfs(N,K);
        System.out.println(count[K]);
    }

    public static void bfs(int start,int goal) {
        Queue<Integer> queue = new LinkedList<>(); // 앞으로 탐색할 곳을 넣을 곳

        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int now = queue.poll();

            if(now == goal)
                break;
            int[] nextPosition = {now - 1, now + 1, now * 2};

            for (int next : nextPosition) {
                if (next < 0 || next > 100000)
                    continue;
                if (visited[next])
                    continue;
                visited[next] = true;
                count[next] = count[now] + 1;
                queue.offer(next);
            }
        }

    }
}