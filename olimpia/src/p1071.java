import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1071 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int [] list = new int [n];

        for (int i = 0; i < n; i++){
            list[i] = Integer.parseInt(st.nextToken());
        }

        int num = Integer.parseInt(br.readLine());

        int divisor = 0, multiple = 0;

        for (int i : list){
            if(num%i==0){
                divisor += i;
            }
            if(i%num == 0){
                multiple += i;
            }
        }
        System.out.println(divisor);
        System.out.println(multiple);
    }
}
