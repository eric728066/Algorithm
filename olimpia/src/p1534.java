import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1534 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());

        int change = Integer.parseInt(st.nextToken());

        if(change == 2){
            String binary = Integer.toBinaryString(n);
            System.out.println(binary);
        } else if(change == 8){
            String octal = Integer.toOctalString(n);
            System.out.println(octal);
        } else if(change == 16){
            String hex = Integer.toHexString(n);
            System.out.println(hex.toUpperCase());
        }
    }
}
