import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    static int[][] arr;
    static int count;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        for (int i = 0; i < T; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            arr = new int[N][M];
            visited = new boolean[N][M];
            count = 0;
            for (int j = 0; j < K; j++) {
                st = new StringTokenizer(br.readLine());
                int X = Integer.parseInt(st.nextToken());
                int Y = Integer.parseInt(st.nextToken());
                arr[Y][X] = 1;
            }
            for (int row = 0; row < N; row++) {
                for (int col = 0; col < M; col++) {
                    if (arr[row][col] == 1 && !visited[row][col]) {
                        bfs(row, col, N, M);
                        count++;
                    }
                }
            }
            System.out.println(count);
        }
    }

    public static void bfs(int row, int col, int N, int M) {
        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{row, col});
        visited[row][col] = true;

        while (!queue.isEmpty()) {
            int[] now = queue.poll();

            int[] di = {-1, 1, 0, 0};
            int[] dj = {0, 0, -1, 1};

            int r = now[0];
            int c = now[1];

            for (int k = 0; k < 4; k++) {
                int ni = r + di[k];
                int nj = c + dj[k];

                if (ni < 0 || ni >= N || nj < 0 || nj >= M)
                    continue;
                if (visited[ni][nj])
                    continue;
                if (arr[ni][nj] == 0)
                    continue;

                visited[ni][nj] = true;
                queue.offer(new int[]{ni, nj});
            }
        }
    }
}