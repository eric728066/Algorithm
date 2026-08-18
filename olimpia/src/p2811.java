import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p2811 {

    static boolean isPrime(int n){
        for (int i = 2; i*i <= n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());


        while (st.hasMoreTokens()){
            int a = Integer.parseInt(st.nextToken());

            if(a == 1){
                System.out.println("number one");
            }else {
                if(isPrime(a)){
                    System.out.println("prime number");
                }else {
                    System.out.println("composite number");
                }
            }
        }
    }
}
