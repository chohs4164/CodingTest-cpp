import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static boolean visited[];
    static int arr[];
    static int depth = 0;
    static int N = 0;
    static int M = 0;

    public static void main(String[] args) throws IOException {

        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken()); //
        M = Integer.parseInt(st.nextToken()); // 수열의 길이
        visited = new boolean[N + 1];
        arr = new int[N + 1];

        dfs(0);
    }

    public static void dfs(int depth) {
        // 재귀 종료 조건
        if (depth == M) {
            for(int i=0;i<M;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
            return;
        }

        for (int i = 1; i <= N; i++) {
            if (visited[i])
                continue;
            visited[i] = true;
            arr[depth] = i;

            dfs(depth+ 1);
            visited[i] =false;
        }
    }
}