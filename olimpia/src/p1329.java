import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1329 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if(n < 1 || n > 100 || (n%2==0)){
            System.out.println("INPUT ERROR!");
        } else {
            int mid = n / 2;

            for (int i = 0; i < n; i++) {
                int empty;
                int star;

                if (i <= mid) {
                    empty = i;
                    star = 2 * i + 1;
                } else {
                    empty = n - i - 1;
                    star = 2 * (n - i) - 1;
                }

                for (int j = 0; j < empty; j++) {
                    System.out.print(" ");
                }

                for (int j = 0; j < star; j++) {
                    System.out.print("*");
                }

                System.out.println();
            }
        }
    }
}
