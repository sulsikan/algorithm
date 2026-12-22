import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] stdList = new int[30];
        for(int i=0; i<28; i++){
            int num = Integer.parseInt(br.readLine());
            stdList[num-1]++;
        }
        for(int i=0; i<30; i++){
            if (stdList[i] == 0) System.out.println(i+1);
        }
    }
}