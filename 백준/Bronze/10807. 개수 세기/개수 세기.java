import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] numList = new int[N];
        for (int i=0; i<N; i++){
            numList[i] = Integer.parseInt(st.nextToken());
        }

        int V = Integer.parseInt(br.readLine());
        int cnt = 0;
        for (int i=0; i<N; i++){
            if (numList[i] == V) cnt++;
        }
        System.out.print(cnt);

    }
}