import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1303 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        int [][] arr = new int [h][w];

        int cnt = 1;

        for (int j = 0; j < h; j++){
            for (int k = 0; k < w; k++){
                arr[j][k] = cnt++;
            }
        }
        for (int j = 0; j < h; j++){
            for (int k = 0; k < w; k++){
                System.out.print(arr[j][k] + ' ');
            }
            System.out.println();
        }
    }
}
