package day2;

import java.util.*;

public class day2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String input = sc.nextLine().trim();
        sc.close();
        
        String[] ranges = input.split(",");
        
        long totalSum = 0;
        
        for (String range : ranges) {
        
            String[] parts = range.trim().split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);
            
            totalSum += range(start, end);
        }
        System.out.println("Sum of all invalid IDs: " + totalSum);
    
    }
    static long range(long start, long end) {
        
        Set<Long> invalidIDs = new HashSet<>();
        
        int maxDigits = String.valueOf(end).length();
        
        for (int patternLength = 1; patternLength <= maxDigits / 2; patternLength++) {
            
            long minPattern = (long) Math.pow(10, patternLength - 1);
            
            long maxPattern = (long) Math.pow(10, patternLength) - 1;
            
            for (long pattern = minPattern; pattern <= maxPattern; pattern++) {
             
                String patternStr = String.valueOf(pattern);
                
                for (int repetitions = 2; patternLength * repetitions <= maxDigits + 1; repetitions++) {
                    
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < repetitions; i++) {
                        sb.append(patternStr);
                    }
                    
                    long invalidID = Long.parseLong(sb.toString());
                    
                    if (invalidID >= start && invalidID <= end) {
                        
                        invalidIDs.add(invalidID);
                    }
                    
                    if (invalidID > end) {
                        break;
                    }
                }
            }
        }
        
        long sum = 0;
        for (long id : invalidIDs) {
            sum += id;
        }
        return sum;
    }
}
