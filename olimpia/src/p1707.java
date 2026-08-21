import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1707 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int [][] arr = new int[n][n];

        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};

        int r = 0;
        int c = 0;
        int dir = 0;

        for (int num = 1; num <= n*n; num++){
            arr[r][c] = num;

            int nr = r + dr[dir];
            int nc = c + dc[dir];

            if(nr < 0 || nr >= n || nc < 0 || nc >= n || arr[nr][nc] != 0){
                dir = (dir + 1)%4;
                nr = r + dr[dir];
                nc = c + dc[dir];
            }

            r = nr;
            c = nc;
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }


    }
}
