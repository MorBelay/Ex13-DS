// מגישים: בלייב מור וחיים אשרף
// כיתה : 50.5

import unit4.collectionsLib.*;

public class Ex13 {

	public static void main(String[] args) {

	    Stack<Integer> s = new Stack<Integer>();

	    s.push(1);
	    s.push(2);
	    s.push(3);

	    System.out.println("Original stack:");
	    System.out.println(s);

	    Stack<Integer> result = reverseStack(s);

	    System.out.println("Reversed stack:");
	    System.out.println(result);

	    System.out.println("Original stack after function:");
	    System.out.println(s);
	}

    // IN: A stack of integers.
    // OUT: A new stack with the elements in reverse order.
    // סיבוכיות: O(n)
    public static Stack<Integer> reverseStack(Stack<Integer> s) {

        Stack<Integer> temp = new Stack<Integer>();
        Stack<Integer> result = new Stack<Integer>();

        while (!s.isEmpty()) {
            int num = s.pop();
            temp.push(num);
            result.push(num);
        }

        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }

        return result;
    }
}