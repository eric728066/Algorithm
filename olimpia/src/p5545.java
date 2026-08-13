import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.logging.Logger;

public class p5545 {

    static Long gcd(Long a, Long b){
        while(b != 0){
            Long r = a%b;
            a = b;
            b = r;
        }

        return a;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        Long P = Long.parseLong(st.nextToken());
        Long V = Long.parseLong(st.nextToken());
        Long K = Long.parseLong(st.nextToken());

        Long gcd = gcd(P+1,V+1);
        Long lcm = P*V/gcd;

        Long both = K / lcm;
        Long pCount = K / P+1 - both;
        Long vCount = K / V+1 - both;
        Long neither = K - pCount - vCount + both;

        System.out.println(both + " " + neither + " " + pCount + " " + vCount);






    }
}
