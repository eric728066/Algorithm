import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1402 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] list = new int[n];
        int compare = 0;
        for(int i = n; i >= 1; i--){
            if(n%i == 0){
                list[i] += 1;
                compare += 1;
            }
        }

        int cnt = 0;
        if(compare>k){
            System.out.println(0);
        }else {
            for (int i = 0; i < list.length; i++){
                if(cnt == k){
                    System.out.println(i);
                }
                if(list[i] == 1){
                    cnt += 1;
                }
            }
        }
    }
}
