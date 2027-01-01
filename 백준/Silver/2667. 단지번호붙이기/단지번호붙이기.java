import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static int[][] arr;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        arr = new int[N][N];
        visited = new boolean[N][N];
        int size = 0;
        List<Integer> sizes = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            String line = br.readLine();

            for (int j = 0; j < line.length(); j++) {
                int num = line.charAt(j) - '0';
                arr[i][j] = num;
            }
        }
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                if (!visited[row][col] && arr[row][col] == 1) {
                    size = bfs(row, col, N);
                    sizes.add(size);
                }
            }
        }
        Collections.sort(sizes);
        System.out.println(sizes.size());
        for (int i = 0; i < sizes.size(); i++) {
            System.out.println(sizes.get(i));
        }
    }

    public static int bfs(int row, int col, int N) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{row, col});
        visited[row][col] = true;
        int count = 1;

        while (!queue.isEmpty()) {
            int[] now = queue.poll();

            int r = now[0];
            int c = now[1];

            int[] di = {0, 0, -1, 1};
            int[] dj = {-1, 1, 0, 0};

            for (int i = 0; i < 4; i++) {
                int ni = r + di[i];
                int nj = c + dj[i];

                if (ni < 0 || ni >= N || nj < 0 || nj >= N)
                    continue;
                if (visited[ni][nj])
                    continue;
                if (arr[ni][nj] == 0)
                    continue;
                visited[ni][nj] = true;
                count++;
                queue.offer(new int[]{ni, nj});
            }
        }
        return count;
    }
}