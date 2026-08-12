import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1002 {
    static long gcd(long a, long b) {
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }

        return a;
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        long gcdResult = Long.parseLong(st.nextToken());
        long lcmResult = gcdResult;

        for (int i = 1; i < n; i++) {
            long num = Long.parseLong(st.nextToken());

            gcdResult = gcd(gcdResult, num);
            lcmResult = lcm(lcmResult, num);
        }

        System.out.println(gcdResult + " " + lcmResult);
    }
}