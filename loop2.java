import java.util.*;
import java.io.*;

class Solution{
    public static void main(String []argh){
        Scanner in = new Scanner(System.in);
        int t = in.nextInt(); // Number of queries

        for (int i = 0; i < t; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            
            int currentSum = a;
            for (int j = 0; j < n; j++) {
                // Calculate the term to add: b * 2^j
                // Math.pow returns a double, so it must be cast to an int
                currentSum += b * (int) Math.pow(2, j); 
                System.out.print(currentSum + " ");
            }
            // Print a new line after each series
            System.out.println();
        }
        in.close();
    }
}
