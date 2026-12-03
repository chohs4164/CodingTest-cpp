import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    static boolean visited[][];
    static int arr[][];
    static int N = 0;
    static int M = 0;
    static int count = 0;
    static int minCount = 0;
    static Queue<int[]> queue = new LinkedList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        visited = new boolean[N][M];
        arr = new int[N][M];

        for (int i = 0; i < N; i++) {
            String inputRow = br.readLine();
            for (int j = 0; j < M; j++) {
                arr[i][j] = inputRow.charAt(j) - '0';
            }
        }
        dfs(0, 0);
        System.out.println(arr[N - 1][M - 1]);
    }

    public static void dfs(int row, int col) {
        int[] di = {-1, 1, 0, 0}; //행 이동
        int[] dj = {0, 0, -1, 1}; //열 이동

        queue.offer(new int[]{row, col});
        visited[row][col] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            row = current[0];
            col = current[1];

            for (int k = 0; k < 4; k++) {
                int ni = row + di[k];
                int nj = col + dj[k];

                if (ni < 0 || nj < 0 || ni >= N || nj >= M)
                    continue;
                if (arr[ni][nj] == 0 || visited[ni][nj])
                    continue;
                visited[ni][nj] = true;
                queue.offer(new int[]{ni, nj});
                arr[ni][nj] = arr[row][col] + 1;
            }
        }
    }
}