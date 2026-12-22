import java.io.*;
import java.util.StringTokenizer;;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] basket = new int[n];

        String line;
        while ((line = br.readLine()) != null && !line.isEmpty()){
            st = new StringTokenizer(line);
            int n1 = Integer.parseInt(st.nextToken());
            int n2 = Integer.parseInt(st.nextToken());
            int ball = Integer.parseInt(st.nextToken());

            for (int i=n1; i<=n2; i++){
                basket[i-1] = ball;
            }
        }
        for (int b:basket) System.out.print(b+" ");
    }
}