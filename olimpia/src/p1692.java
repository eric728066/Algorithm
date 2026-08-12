import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1692 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());

        int first, second, third;

        third = a*(b/100);
        b = b%100;

        second = a*(b/10);
        b = b%10;

        first = a*b;

        int [] list = {first, second, third};

        for(int l : list){
            System.out.println(l);
        }

        third *= 100;
        second *= 10;
        int sum = first+second+third;
        System.out.println(sum);


    }
}
