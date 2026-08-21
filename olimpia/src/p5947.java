import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5947 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if(n < 1 || n > 50 || (n%2==0)){
            System.out.println("INPUT ERROR!");
        }else{
            boolean turn = false;

            int write = 1;

            for (int i = 0; i < n; i++){
                if(i == n/2){
                    turn = true;
                }

                if(!turn){
                    for (int j = 1; j <= write; j++){
                        System.out.print(j + " ");
                    }
                    write++;
                }else {
                    for (int j = 1; j <= write; j++){
                        System.out.print(j + " ");
                    }
                    write--;
                }
                System.out.println();
            }
        }
    }
}
