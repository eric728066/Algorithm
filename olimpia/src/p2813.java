import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2813 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int m = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(st.nextToken());

        boolean [] prime = new boolean[10000001];

        for (int i = 0; i <= 10000001; i++){
            prime[i] = true;
        }

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i*i <= 10000000; i++){
            if(prime[i]){
                for (int j = i*i; j <= 10000000; j+=i){
                    prime[j] = false;
                }
            }
        }

        int cnt = 0;

        for (int i = n; i <= m; i++){
            if(prime[i]){
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}
