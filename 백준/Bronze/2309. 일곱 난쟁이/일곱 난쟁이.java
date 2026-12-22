
import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int[] list = new int[9];
        for (int i=0; i<9; i++){
            list[i] = Integer.parseInt(br.readLine());
        } Arrays.sort(list);

        int sum = 0;
        for (int h:list) sum += h;

        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if (sum - list[i] - list[j] == 100){
                    for (int k=0; k<9; k++){
                        if (k == i || k == j) continue;
                        System.out.println(list[k]);
                    }
                    return;
                }
            }
        }
        
    }
}