import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

class Main {
    static int maxCount = 0;
    static int[] count; // 각 노드번호 별 최대 탐색 가능 수
    static ArrayList<Integer>[] connection;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken()); // 노드 수
        int M = Integer.parseInt(st.nextToken()); // 연결 선 수

        count = new int[N + 1];
        connection = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            connection[i] = new ArrayList<Integer>();
        }

        // 연결 관계 정리
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int to = Integer.parseInt(st.nextToken()); // ~가
            int from = Integer.parseInt(st.nextToken()); // 를 신뢰
            connection[from].add(to);
        }

        for (int i = 1; i <= N; i++) {
            visited = new boolean[N + 1];
            visited[i] = true;
            // 각 컴퓨터에서 시작했을 때
            dfs(i, i);
        }
        for (int i = 1; i <= N; i++) {
            maxCount = Math.max(count[i], maxCount);
        }
        for (int i = 1; i <= N; i++) {
            if (count[i] == maxCount)
                sb.append(i).append(" ");
        }
        System.out.println(sb);
    }

    public static void dfs(int start, int from) {
        count[start]++;
        for (int i = 0; i < connection[from].size(); i++) {
            // 넘어갈 경우
            if (visited[connection[from].get(i)])
                continue;

            // 더 들어갈 경우
            if (!visited[connection[from].get(i)]) // 다음 연결이 있는데 아직 안갔을 경우
            {
                visited[connection[from].get(i)] = true;
                dfs(start, connection[from].get(i));
            }
        }
    }
}