import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p1291 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str;
        while((str = br.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(str);

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if(a < 2 || b > 9 || a > 9 || b < 2){
                System.out.println("INPUT ERROR!");
            } else if(a > b){
                for (int i = 1; i < 10; i++){
                    for (int j = a; j >= b; j--){
                        System.out.printf(j + " * " + i + " =" + "%3d" + "   ", j*i );
                    }
                    System.out.println();
                }
            } else {
                for (int i = 1; i < 10; i++){
                    for (int j = a; j <= b; j++){
                        System.out.printf(j + " * " + i + " =" + "%3d" + "   ", j*i );
                    }
                    System.out.println();
                }
            }
        }

    }
}
