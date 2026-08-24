import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class p1337 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int [] dr = {1, 0, -1};
        int [] dc = {1, -1,0};
        int dir = 0;

        int [][] arr = new int [n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(arr[i], -1);
        }

        int sum = 0;
        int r = 0;
        int c = 0;

        for (int i = 1; i <= n; i++){
            sum += i;
        }

        for (int i = 0; i < sum; i++){
            arr[r][c] = i%10;

            int nr = r + dr[dir];
            int nc = c + dc[dir];

            if(nr < 0 || nc < 0 || nr >= n || nc >= n || (arr[nr][nc] != -1)){
                dir = (dir+1)%3;

                nr = r + dr[dir];
                nc = c + dc[dir];
            }

            r = nr;
            c = nc;
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j <= i; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
