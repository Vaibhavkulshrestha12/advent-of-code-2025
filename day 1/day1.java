import java.util.*;

public class day1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 

        int start_pos = 50; // starting position 
        int zero = 0;

        while(sc.hasNextLine()){
            String line = sc.nextLine().trim();
            if(line.isEmpty()) continue;

            char dir = line.charAt(0);  // we will verify whether it's L or R
            int dist = Integer.parseInt(line.substring(1)); // rest of the distance
            
            if( dir == 'L'){
               
                if (start_pos == 0 && dist > 0) {
                    
                    zero += dist / 100;
                } else if (dist >= start_pos) {
                    
                    zero++;
                    
                    int remaining = dist - start_pos;
                    zero += remaining / 100;
                }
                
                int end_pos = (start_pos - dist) % 100;
                if(end_pos < 0){
                    end_pos += 100;
                }
                start_pos = end_pos;
                
            } else if( dir == 'R'){
                
                
                if (start_pos == 0 && dist > 0) {
                    
                    zero += dist / 100;
                } else {
                    int steps_to_first_zero = 100 - start_pos;
                    if (dist >= steps_to_first_zero) {
                       
                        zero++;
                        
                        int remaining = dist - steps_to_first_zero;
                        zero += remaining / 100;
                    }
                }
                
                int end_pos = (start_pos + dist) % 100;
                start_pos = end_pos;
            }
        }
        sc.close();
        System.out.println("The password is: " + zero);
    } 
}
