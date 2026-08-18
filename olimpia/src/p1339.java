import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1339 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        char[][] arr = new char [n][n];

        if(n < 1 || n > 100 || (n%2 == 0)){
            System.out.println("INPUT ERROR");
        }else {
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    arr[i][j] = ' ';
                }
            }

            int cnt = 0;

            for(int col = n/2; col >= 0; col--){
                for (int row = col; row <= n-1-col; row++){
                    if(cnt % 26 == 0){
                        cnt = 0;
                    }
                    arr[row][col] = (char)('A' + cnt++);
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
}
