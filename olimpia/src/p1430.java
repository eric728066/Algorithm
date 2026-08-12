import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1430 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int c = Integer.parseInt(br.readLine());

        int [] list = new int [10];

        int sum = a*b*c;

        String s = String.valueOf(sum);

        for (int i = 0; i < s.length(); i++){
            int digit = s.charAt(i) - '0';
            list[digit] += 1;
        }

        for(int n : list){
            System.out.println(n);
        }
    }
}
