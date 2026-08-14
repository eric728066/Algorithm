import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5932 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int [][] arr = new int[n][n];

        for (int i = 0; i < n; i++){
            if(i % 2 == 0){
                for (int j = 0; j < n; j++){
                    arr[i][j] = j+1;
                }
            } else {
                for (int k = n-1; k >= 0; k--){
                    arr[i][k] = n-k;
                }
            }
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
