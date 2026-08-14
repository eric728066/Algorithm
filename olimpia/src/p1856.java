import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1856 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        int [][] arr = new int[h][w];

        int cnt = 1;

        for (int i = 0; i < h; i++){
            if(i % 2 == 0){
                for(int j = 0; j < w; j++){
                    arr[i][j] = cnt++;
                }
            } else{
                for(int j = w-1; j >= 0; j--){
                    arr[i][j] = cnt++;
                }
            }
        }

        for (int i = 0; i < h; i++){
            for (int j = 0; j < w; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
