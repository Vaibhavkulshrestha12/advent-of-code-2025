package day3;
import java.util.*;

public class day3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long digits = 0;
        
        while(sc.hasNextLine()){
            String bank = sc.nextLine().trim();
            if(bank.isEmpty()) continue;
            
            long maxdigits = max(bank);
            digits += maxdigits;
        }
        
        System.out.println(digits);
        sc.close();
    }
    
    static long max(String bank){
        int n = bank.length();
        int targetDigits = 12;
        
        if(n == targetDigits){
            return Long.parseLong(bank);
        }
        
        if(n < targetDigits){
            return Long.parseLong(bank);
        }
        
        StringBuilder result = new StringBuilder();
        int toSkip = n - targetDigits; 
        int startIndex = 0;
        
        for(int i = 0; i < targetDigits; i++){
            
            char maxDigit = '0';
            int maxPos = startIndex;
            
            int endIndex = startIndex + toSkip + 1;
            
            for(int j = startIndex; j < endIndex && j < n; j++){
                if(bank.charAt(j) > maxDigit){
                    maxDigit = bank.charAt(j);
                    maxPos = j;
                }
            }
            
            result.append(maxDigit);
            toSkip -= (maxPos - startIndex);
            startIndex = maxPos + 1;
        }
        
        return Long.parseLong(result.toString());
    }
}

