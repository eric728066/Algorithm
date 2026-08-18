import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1009 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        while (!(str = br.readLine()).equals("0")) {

            int n = str.length();

            StringBuilder sb = new StringBuilder();

            int sum = 0;

            for (int i = n-1; i >= 0; i--){
                sum += str.charAt(i) - '0';
                sb.append(str.charAt(i));
            }

            int reverse = Integer.parseInt(sb.toString());

            System.out.println(reverse + " " + sum);
        }
    }
}
