import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p4977 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        double num = Double.parseDouble(br.readLine());

        long integerPart = (long) num;
        double fractionPart = num - integerPart;

        String binary = Long.toBinaryString(integerPart) + ".";

        int count = 0;
        while (count <4){
            fractionPart *= 2;

            if(fractionPart >=1){
                binary +="1";
                fractionPart -= 1;
            } else {
                binary += "0";
            }

            count++;
        }
        System.out.println(binary);
    }
}
