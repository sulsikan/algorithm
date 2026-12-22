import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean asc = true, desc = true;

        for (int i = 1; i <= 8; i++) {
            int n = sc.nextInt();
            if (n != i) asc = false;       // 1, 2, ..., 8과 다르면
            if (n != 9 - i) desc = false;  // 8, 7, ..., 1과 다르면
        }

        if (asc) System.out.println("ascending");
        else if (desc) System.out.println("descending");
        else System.out.println("mixed");
    }
}