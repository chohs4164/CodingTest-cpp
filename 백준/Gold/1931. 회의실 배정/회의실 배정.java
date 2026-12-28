import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int answer = 0;
        int N = Integer.parseInt(br.readLine());
        int[][] timetable = new int[N][2];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            timetable[i][0] = start;
            timetable[i][1] = end;
        }
        Arrays.sort(timetable, (a, b) -> {
                    if (a[1] == b[1]) {
                        return Integer.compare(a[0], b[0]);
                    }
                    return Integer.compare(a[1], b[1]);
                }
        );
        int prevEnd = 0;
        for (int i = 0; i < N; i++) {
            if (prevEnd <= timetable[i][0]) {
                prevEnd = timetable[i][1];
                answer++;
            }
        }
        System.out.println(answer);
    }
}