import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static int[][] arr;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int M = Integer.parseInt(st.nextToken()); // 세로
        int N = Integer.parseInt(st.nextToken()); // 가로
        int K = Integer.parseInt(st.nextToken()); // 직사각형 갯수
        int size = 0;
        List<Integer> sizes = new ArrayList<>();
        arr = new int[M][N];
        visited = new boolean[M][N];

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            for (int y = y1; y < y2; y++) {
                for (int x = x1; x < x2; x++) {
                    arr[M - 1 - y][x] = 1;
                }
            }
        }

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j] && arr[i][j] == 0) {
                    size = bfs(i, j, M, N);
                    sizes.add(size);
                }
            }
        }
        Collections.sort(sizes);
        System.out.println(sizes.size());
        for (int i = 0; i < sizes.size(); i++) {
            sb.append(sizes.get(i)).append(" ");
        }
        System.out.println(sb);
    }

    public static int bfs(int row, int col, int M, int N) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{row, col});
        visited[row][col] = true;
        int count = 1;

        while (!queue.isEmpty()) {
            int[] now = queue.poll();
            int r = now[0];
            int c = now[1];

            int[] di = {0, 0, -1, 1};
            int[] dj = {1, -1, 0, 0};

            for (int i = 0; i < 4; i++) {
                int ni = r + di[i];
                int nj = c + dj[i];

                if (ni < 0 || ni >= M || nj < 0 || nj >= N)
                    continue;
                if (visited[ni][nj])
                    continue;
                if (arr[ni][nj] == 1)
                    continue;
                visited[ni][nj] = true;
                count++;
                queue.offer(new int[]{ni, nj});
            }
        }
        return count;
    }
}