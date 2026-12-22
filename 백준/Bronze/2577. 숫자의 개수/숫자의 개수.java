import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int c = Integer.parseInt(br.readLine());

        String calcResult = String.valueOf(a*b*c);
        int[] count = new int[10];

        for (int i = 0; i < calcResult.length(); i++){
            count[calcResult.charAt(i) - '0']++;
        }

        for (int i = 0; i < count.length; i++){
            System.out.println(count[i]);
        }

        
    }
}