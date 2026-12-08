import java.util.Scanner;

public class Program161chef {
    public static void main(String[] args) {
        // https://www.codechef.com/practice/course/arrays/ARRAYS/problems/CS2023_STK?tab=statement
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            
            int count1 = 0;
            int count2 = 0;
            int max1 = 0;
            int max2 = 0;
            
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }
            for(int i=0;i<n;i++){
                if(a[i] > 0){
                    count1++;
                    if(count1 > max1){
                        max1 = count1;
                    }
                }
                else{
                    count1 = 0;
                }
            
                if(b[i] > 0){
                    count2++;
                    
                    if(count2 > max2){
                        max2 = count2;
                    }
                }
                else{
                    count2 = 0;
                }
            }
            
            if(max1 > max2){
                System.out.println("Om");
            }
            else if(max1 < max2){
                System.out.println("Addy");
            }
            else{
                System.out.println("Draw");
            }
        }
       scanner.close(); 
    }
}
