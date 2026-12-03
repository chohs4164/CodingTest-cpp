import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long A = Integer.parseInt(st.nextToken());
        long B = Integer.parseInt(st.nextToken());
        long C = Integer.parseInt(st.nextToken());
        long answer = pow(A,B,C);

        System.out.println(answer);
    }
    public static long pow(long A, long B, long C){
        if(B==1)
            return A % C;

        long temp = pow(A,B / 2 , C);

        if(B % 2 ==0){
            return (temp * temp) % C;
        } else{
            return ((temp*temp) % C * A) % C;
        }
    }
}