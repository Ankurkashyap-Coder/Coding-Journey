import java.util.Scanner;

public class Program158chef {
    public static void main(String[] args) {
        // https://www.codechef.com/practice/course/arrays/ARRAYS/problems/COMPRESSVD
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of tests user want to check");
        if(sc.hasNextInt()){
            
            int T = sc.nextInt();
            
            for(int i=0;i<T;i++){
                int count = 0;
                System.out.println("Enter the size of array");
                int N = sc.nextInt();
                
                int[] A = new int[N];
                System.out.println("Enter the elements in Array");
                for(int j=0;j<N;j++){
                    A[j] = sc.nextInt();
                }
                for(int k=0;k<N-1;k++){
                    if(A[k] == A[k+1]){
                        count++;
                    }
                }
                System.out.println("The minimum number of frames chef can achieve is : ");
                System.out.println(N - count);
            }
        }
        sc.close();
    }
}