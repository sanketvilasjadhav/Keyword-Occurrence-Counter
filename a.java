import java.util.*;
import java.util.regex.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();
        
        // Regex pattern for the word 'error', case-insensitive
        Pattern pattern = Pattern.compile("\\berror\\b", Pattern.CASE_INSENSITIVE);
        
        // Process each line
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            Matcher matcher = pattern.matcher(line);
            int count = 0;
            
            while (matcher.find()) {
                count++;  // Increment for each match
            }
            
            // Build JSON string for this line
            results.add("{\"count\":" + count + "}");
        }
        
        scanner.close();
        
        // Print final JSON array
        System.out.print("[");
        for (int i = 0; i < results.size(); i++) {
            System.out.print(results.get(i));
            if (i < results.size() - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}
