import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p5934 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int empty = 0;

        int star = (n/2)+1;

        boolean swich = false;

        if(n < 0 || n > 100 || (n%2==0)){
            System.out.println("INPUT ERROR!");
        } else{
            for (int i = 1; i <= n; i++){

                if (star == 1){
                    swich = true;
                }

                for (int j = 0; j < empty; j++){
                    System.out.print(" ");
                }

                if (empty != n/2){
                    empty++;
                }

                for (int j = 0; j < star; j++){
                    System.out.print("*");
                }

                if(!swich){
                    star--;
                }else{
                    star++;
                }
                System.out.println();
            }
        }
    }
}
