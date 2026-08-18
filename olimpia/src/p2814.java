import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p2814 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String binary = br.readLine();

        int decimal = Integer.parseInt(binary,2);

        System.out.println(decimal);
    }
}
