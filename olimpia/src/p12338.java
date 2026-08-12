import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p12338 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        if(a < b){
            for(int i = a; i <= b; i++){
                for(int j = 1; j < 10; j++){
                    System.out.println(i + " " + "*" + " " + j + "=" + " " + (i*j));
                }
                System.out.println();
            }
        }else{
            for(int i = a; i <= b; i--){
                for(int j = 1; j < 10; j++){
                    System.out.println(i + " " + "*" + " " + j + "=" + " " + (i*j));
                }
                System.out.println();
            }
        }
    }
}
