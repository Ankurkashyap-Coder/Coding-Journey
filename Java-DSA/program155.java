import java.util.*;
class Seive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of the number you want to check Prime");
        int n = sc.nextInt();

        boolean[] prime = new boolean[n + 1];
        Sieve(n, prime);
        sc.close();
    }

    static void Sieve(int n, boolean[] primes){
        for(int i=2; i*i <= n; i++){
            if(!primes[i]){
                for(int j = i * 2;j<=n;j += i){
                    primes[j] = true;
                }
            }
        }
        System.out.println("The Prime numbers are : ");
        for(int i=2;i<=n;i++){
            if(!(primes[i])){
                System.out.print(i + " ");
            }
        }
    }
    
}