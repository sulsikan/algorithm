import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] basket = new int[n];
        for (int i=0; i<n; i++){
            basket[i] = i+1;
        }

        int tmp;
        for (int i=0; i<m; i++){
            st = new StringTokenizer(br.readLine());
            int n1 = Integer.parseInt(st.nextToken());
            int n2 = Integer.parseInt(st.nextToken());
            tmp = basket[n1-1];
            basket[n1-1] = basket[n2-1]; 
            basket[n2-1] = tmp;
        }
        StringBuilder sb = new StringBuilder();
        for (int b:basket) sb.append(b).append(" ");
            
        System.out.print(sb);
    }
}