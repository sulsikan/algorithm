import java.io.*;
import java.util.StringTokenizer;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean asc = true, desc = false;

        int[] inputList = new int[8];
        int[] ascList = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] descList = {8, 7, 6, 5, 4, 3, 2, 1};

        for (int i=0; i<8; i++){
            inputList[i] = Integer.parseInt(st.nextToken());
        }

        for (int i=0; i<8; i++){
            if (asc==true && ascList[i] == inputList[i]){
                continue;
            } else{
                asc = false;
                desc = true;
                break;
            }
        }
        for (int i=0; i<8; i++){
            if (desc && descList[i] == inputList[i]){
                continue;
            }else{
                desc = false;
                break;
            }
        }
        
        if (asc) {
            System.out.print("ascending");
        }else if(desc){
            System.out.print("descending");
        }else{
            System.out.print("mixed");
        }  
    }
}