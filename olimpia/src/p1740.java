import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1740 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int m = Integer.parseInt(br.readLine());

        int n = Integer.parseInt(br.readLine());

        boolean [] prime = new boolean [10001];

        for (int i = 0; i <= 10000; i++){
            prime[i] = true;
        }

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i*i <= 10000; i++){
            if(prime[i]){
                for (int j = i*i; j <= 10000; j += i){
                    prime[j] = false;
                }
            }
        }

        int sum = 0;
        int min = Integer.MAX_VALUE;

        boolean isThere = false;

        for (int i = m; i<=n; i++){
            if(prime[i]){
                sum += i;
                min = Math.min(min,i);
                isThere = true;
            }
        }

        if(isThere){
            System.out.println(sum);
            System.out.println(min);
        } else {
            System.out.println(-1);
        }
    }
}
