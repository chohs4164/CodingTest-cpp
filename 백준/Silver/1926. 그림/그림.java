import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    static boolean[][] visited;
    static int[][] arr;
    static int count = 0; // 그림 개수
    static int area = 0;
    static int maxArea = 0;
    static int n = 0;
    static int m = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int answer = 0;
        StringTokenizer input = new StringTokenizer(br.readLine());
        n = Integer.parseInt(input.nextToken());
        m = Integer.parseInt(input.nextToken());
        visited = new boolean[n][m];
        arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            StringTokenizer current_row = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(current_row.nextToken());
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 1 && !visited[i][j]) {
                    visited[i][j] = true;
                    count++;
                    area = 1;
                    dfs(i, j);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        System.out.println(count + "\n" + maxArea);
    }

    public static void dfs(int row, int col) {
        int[] di = {-1, 1, 0, 0}; // 행의 변화량
        int[] dj = {0, 0, -1, 1}; // 열의 변화량

        for (int k = 0; k < 4; k++) {
            int ni = row + di[k];
            int nj = col + dj[k];

            if (ni < 0 || nj < 0 || ni >= n || nj >= m) {
                continue;
            }
            // 만약 그림의 영역이 아니거나 만약 방문을 했던 곳이라면
            if (arr[ni][nj] == 0 || visited[ni][nj])
                continue;

            visited[ni][nj] = true;
            area++;
            // 그림의 영역이고 방문을 안했던 곳이라면
            dfs(ni, nj);
        }
    }
}
