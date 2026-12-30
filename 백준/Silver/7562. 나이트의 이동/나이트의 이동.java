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
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for (int i = 0; i < T; i++) {
            int count = 0;
            int l = Integer.parseInt(br.readLine());
            arr = new int[l][l];
            visited = new boolean[l][l];

            st = new StringTokenizer(br.readLine());
            int currentRow = Integer.parseInt(st.nextToken());
            int currentCol = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            int targetRow = Integer.parseInt(st.nextToken());
            int targetCol = Integer.parseInt(st.nextToken());

            System.out.println(bfs(currentRow, currentCol, targetRow, targetCol, l));
        }
    }

    public static int bfs(int currentRow, int currentCol, int targetRow, int targetCol, int l) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{currentRow, currentCol});
        visited[currentRow][currentCol] = true;

        while (!queue.isEmpty()) {
            int[] now = queue.poll();

            int[] di = {-1, -2, -2, -1, 1, 2, 2, 1};
            int[] dj = {-2, -1, 1, 2, -2, -1, 1, 2};

            int r = now[0];
            int c = now[1];

            if (r == targetRow && c == targetCol)
                return arr[targetRow][targetCol];
            for (int i = 0; i < 8; i++) {
                int ni = r + di[i];
                int nj = c + dj[i];

                if (ni < 0 || ni >= l || nj < 0 || nj >= l)
                    continue;
                if (visited[ni][nj])
                    continue;
                visited[ni][nj] = true;
                arr[ni][nj] = arr[r][c] + 1;
                queue.offer(new int[]{ni, nj});
            }
        }
        return -1;
    }
}