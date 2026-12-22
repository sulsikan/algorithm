
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String height;
        List<Integer> list = new ArrayList<>();

        while ((height = br.readLine()) != null && !height.isEmpty()){
            list.add(Integer.parseInt(height));
        }
        Collections.sort(list);

        int sum = 0;
        for (int h: list) sum+=h;
        int re;

        for (int i=0; i<9; i++){
            for (int j=i+1; j<9; j++){
                re = sum - list.get(i) - list.get(j);

                if (re==100){
                    for (int h:list) {
                        if (h == list.get(i) || h == list.get(j)) continue;
                        System.out.println(h);
                    }
                    return;
                }

            }
        }
        
    }
}