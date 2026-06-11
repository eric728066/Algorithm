import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5186 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder output = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= T; tc++){
            String input = br.readLine().trim();

            String decimal = input.substring(2);

            long numerator = Long.parseLong(decimal);
            long denominator = 1;

            for (int i = 0; i < decimal.length(); i++){
                denominator *= 10;
            }

            StringBuilder binary = new StringBuilder();

            for (int i = 0; i < 12; i++){
                numerator *= 2;

                if(numerator >= denominator){
                    binary.append('1');
                    numerator -= denominator;
                } else {
                    binary.append('0');
                }

                if(numerator == 0){
                    break;
                }
            }

            output.append('#').append(tc).append(' ');

            if (numerator == 0){
                output.append(binary);
            } else {
                output.append("overflow");
            }

            output.append('\n');

        }

        System.out.println(output);
    }
}
