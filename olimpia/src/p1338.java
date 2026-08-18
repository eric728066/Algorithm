import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.function.BiFunction;

public class p1338 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());


        char [][] arr = new char [n][n];

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                arr[i][j] = ' ';
            }
        }

        int start = 0;

        int cnt = 0;

        for (int k = 0; k < n; k++){
            for (int i = start; i < n; i++){
                if(cnt % 26 == 0){
                    cnt = 0;
                }
                arr[i][n-i-1] = (char) ('A' + cnt++);
            }
            start++;
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
