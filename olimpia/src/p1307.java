import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1307 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        char [][] arr = new char[n][n];

        int cnt = 0;

        for (int i = n-1; i >= 0; i--){
            for(int j = n-1; j >= 0; j--){
                if(cnt % 26 == 0){
                    cnt = 0;
                }
                arr[j][i] = (char)('A' + cnt++);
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
