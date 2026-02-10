import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {
    public static String checkRotation(int arr[][],int n) {
        String s = "";
        for(int j=0;j<n;j++) {
            s += arr[0][j];
            
        }
        s += s;
        for(int i=0;i<n;i++) {
            String temp = "";
            for(int j=0;j<n;j++) {
                temp += arr[i][j];
            }
        
            if(s.indexOf(temp) == -1) {
                return "NO";
            }
    }
        return "YES";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println(checkRotation(arr,n));
    }
}
