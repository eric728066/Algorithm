import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p12422 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line;

        while ((line = br.readLine()) != null){
            StringTokenizer st = new StringTokenizer(line);

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if(a<2 || b>9){
                System.out.println("INPUT ERROR!");
            } else if (a<b) {
                for (int i = a; i <= b; i++){
                    for (int j = 1; j < 10; j++) {
                        System.out.println(i + " " + "*" + " " + j + " " + "=" + " " + i*j);
                    }
                    System.out.println();
                }
            } else {
                for (int i = a; i >= b; i--){
                    for (int j = 1; j < 10; j++) {
                        System.out.println(i + " " + "*" + " " + j + " " + "=" + " " + i*j);
                    }
                    System.out.println();
                }
            }
            System.out.println();
        }
    }
}
