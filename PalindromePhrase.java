import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int T = sc.nextInt();
        sc.nextLine(); // consume newline
        
        for (int t = 0; t < T; t++) {
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();
            
            // Filter alphanumeric characters and convert to lowercase
            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (Character.isLetterOrDigit(ch)) {
                    char lower = Character.toLowerCase(ch);
                    stack.push(lower);
                    queue.add(lower);
                }
            }
            
            boolean isPalindrome = true;
            while (!stack.isEmpty() && !queue.isEmpty()) {
                if (!stack.pop().equals(queue.remove())) {
                    isPalindrome = false;
                    break;
                }
            }
            
            System.out.println(isPalindrome ? "Yes" : "No");
        }
        
        sc.close();
    }
}