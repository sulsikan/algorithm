import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        String num2 = sc.next();
        int sum = 0, num = 1;

        for(int i=2; i>=0; i--){
            int nowNum = num2.charAt(i) - '0';
            nowNum = num1 * nowNum;
            System.out.println(nowNum);
            sum = sum + nowNum * num;
            num = num * 10;
        }
        System.out.print(sum);

    }   
}