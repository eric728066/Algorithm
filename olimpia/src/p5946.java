import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5946 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int cnt = 1 + (n-1)*2;

        int a = 0;

        int empty = 0;

        if (n < 1 || 50 < n || (n%2==0)){
            System.out.println("INPUT ERROR!");
        }else {
            for (int i = cnt; i >= 1; i-=2){

                for (int j = 0; j <empty; j++){
                    System.out.print(" ");
                }

                for (int j = 0; j < i; j++){
                    System.out.print(a + " ");
                }
                a++;
                empty += 2;
                System.out.println();
            }
        }
    }
}
