import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  //to read values from users

        int n = sc.nextInt();  //to read n value(size of array)
        int[] arr = new int[n];  //creating a array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int d = sc.nextInt();  //number to search
        int index = -1;     //initially not found
        for (int i = 0; i < n; i++) {
            if (arr[i] == d) {
                index = i;   //found
                break;     
            }
        }

        System.out.println(index);  // Printing the result
    }
}
