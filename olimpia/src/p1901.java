import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1901 {

    static boolean isPrime(int n){
        if(n < 2){
            return false;
        }

        for (int i = 2; i*i <= n; i++){
            if(n%i==0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++){
           int a = Integer.parseInt(br.readLine());

           if(isPrime(a)){
               System.out.println(a);
           }else {
               int cnt = 1;

               while (true) {
                   int left = a - cnt;
                   int right = a + cnt;

                   boolean f = left >= 1 && isPrime(left);
                   boolean s = right <= 1000000 && isPrime(right);

                   if (f || s) {
                       if (f) System.out.print(left);
                       if (f && s) System.out.print(" ");
                       if (s) System.out.print(right);
                       System.out.println();
                       break;
                   }

                   cnt++;
               }

           }
        }
    }
}
