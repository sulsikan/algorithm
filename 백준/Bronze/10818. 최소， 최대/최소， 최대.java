import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] numList = new int[N];
        int max = -1000000, min = 1000000;

        for (int i=0; i<N; i++){
            numList[i] = Integer.parseInt(st.nextToken());

            if (numList[i] > max) max = numList[i];
            if (numList[i] < min) min = numList[i];
        }
        System.out.printf("%d %d", min, max);
    }
}