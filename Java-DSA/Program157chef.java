import java.util.Scanner;

public class Program157chef {
    public static void main(String[] args) {
        // https://www.codechef.com/practice/course/arrays/ARRAYS/problems/RATINGINPRAC
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of tests user want to check");
        int t = scanner.nextInt();

        while (t-- > 0) {
            int count = 0; // To check whether next coming number is greater than previous or not
            System.out.println("Enter the size of array");
            int n = scanner.nextInt();
            int[] d = new int[n];
            System.out.println("Enter the elements to check whether the rating is in correct format or not");
            for (int i = 0; i < n; i++) {
                d[i] = scanner.nextInt();
            }
            
            for(int k = 0;k<n-1;k++){
                if(d[k] > d[k+1]){
                    count = 1;
                }
            }
            System.out.println("Is the reading is in corrrect format?");
            if(count == 1){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }
            
        }
        scanner.close();
    }
}
