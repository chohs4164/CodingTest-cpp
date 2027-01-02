import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    static int arr[];
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int F = Integer.parseInt(st.nextToken()); // 최고층
        int S = Integer.parseInt(st.nextToken()); // 강호의 현재층
        int G = Integer.parseInt(st.nextToken()); // 목적지층
        int U = Integer.parseInt(st.nextToken()); // +
        int D = Integer.parseInt(st.nextToken()); // -

        arr = new int[F + 1];
        visited = new boolean[F + 1];

        int answer = bfs(F, S, G, U, D);
        if (answer == -1)
            System.out.println("use the stairs");
        else
            System.out.println(answer);
    }

    public static int bfs(int F, int S, int G, int U, int D) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(S);
        visited[S] = true;

        if (S == G)
            return 0;
        while (!queue.isEmpty()) {
            int now = queue.poll();

            int[] next = {U, -D};
            for (int i = 0; i < 2; i++) {
                int nextFloor = now + next[i];

                if (nextFloor > F || nextFloor < 1)
                    continue;
                if (visited[nextFloor])
                    continue;
                if (nextFloor == G) {
                    visited[nextFloor] = true;
                    return arr[now] + 1;
                }
                visited[nextFloor] = true;
                arr[nextFloor] = arr[now] + 1;
                queue.offer(nextFloor);
            }
        }
        return -1;
    }
}