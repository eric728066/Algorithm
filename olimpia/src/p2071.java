import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2071 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int [][] arr = new int[n][n];

        for (int i = 0; i < n; i++){
            for (int j = 0; j <= i; j++){
                if(j == 0 || j == i){
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
                }
            }
        }

        if(m == 1){
            for (int i = 0; i < n; i++){
                for (int j = 0; j <= i; j++){
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        } else if (m == 2){
            for (int i = n - 1; i >= 0; i--){
                for (int s = 0; s < n - 1 - i; s++){
                    System.out.print(" ");
                }

                for (int j = 0; j <= i; j++){
                    System.out.print(arr[i][j] + " ");
                }

                System.out.println();
            }
        } else if (m == 3) {
            for (int j = n - 1; j >= 0; j--){
                for (int i = n - 1; i >= j; i--){
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
