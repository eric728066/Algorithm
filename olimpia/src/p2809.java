import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.ArrayList;

public class p2809 {
    //약수
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        ArrayList<Integer> small = new ArrayList<>();
        ArrayList<Integer> big = new ArrayList<>();

        for (int i = 1; i*i <= n; i++){
            if(n%i == 0){
                small.add(i);

                if (i != n/i){
                    big.add(n/i);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int x : small){
            sb.append(x).append(' ');
        }

        for (int i = big.size() - 1; i >= 0; i--){
            sb.append(big.get(i)).append(' ');
        }

        System.out.println(sb);
    }
}
