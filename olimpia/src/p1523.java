import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1523 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());

        int kinds = Integer.parseInt(st.nextToken());

        if (n < 1 || n > 100 || kinds < 1 || kinds > 3) {
            System.out.println("INPUT ERROR!");
            return;
        }

        if(kinds == 1){
            for (int i = 1; i <= n; i++){
                for (int j = 1; j <= i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if(kinds == 2){
            for (int i = 1; i <= n; i++){
                for (int j = 1; j <= n - i + 1; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if (kinds == 3){
            for (int i = 1; i <= n; i++){
                for (int j = 1; j <= n - i; j++){
                    System.out.print(" ");
                }

                for (int j = 1; j <= 2 * i -1; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
