import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5945 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if (n < 1 || n > 50 || n % 2 == 0) {
            System.out.println("INPUT ERROR!");
            return;
        }

        int num = 1;

        for (int i = 1; i <= n; i++) {
            int[] arr = new int[i];

            if (i % 2 == 1) {
                for (int j = 0; j < i; j++) {
                    arr[j] = num++;
                }
            } else {
                for (int j = i - 1; j >= 0; j--) {
                    arr[j] = num++;
                }
            }

            for (int j = 0; j < i; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }
}
