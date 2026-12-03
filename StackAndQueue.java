import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackAndQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int T = sc.nextInt();
        sc.nextLine(); // consume newline
        
        for (int t = 0; t < T; t++) {
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();
            
            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }
            
            // Format output as [CH1 CH2 ...] without commas
            System.out.println(formatCollection(stack) + " " + formatCollection(queue));
        }
        
        sc.close();
    }
    
    private static String formatCollection(Iterable<Character> col) {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (char c : col) {
            if (!first) {
                sb.append(" ");
            }
            sb.append(c);
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
}