import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class p3106 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        while ((str = br.readLine()) != null) {
            if(str.equals("0")){
                break;
            }
            StringTokenizer st = new StringTokenizer(str);

            int firstForm = Integer.parseInt(st.nextToken());

            String n = st.nextToken();

            int secondForm = Integer.parseInt(st.nextToken());

            Long decimal = Long.parseLong(n,firstForm);
            String answer = Long.toString(decimal,secondForm).toUpperCase();

            System.out.println(answer);

        }
    }
}
