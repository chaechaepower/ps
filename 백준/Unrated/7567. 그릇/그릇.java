import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Deque<Character> deque=new ArrayDeque<>();
		int height=0;
		
		for(char ch:br.readLine().toCharArray()) {
			if(deque.isEmpty()) {
				height+=10;
			}
			
			else if(deque.peekFirst()== ch) {
				height+=5;
			}
			
			else {
				height+=10;
			}
			
		    deque.offerFirst(ch);
		}

		System.out.println(height);
	}
}

/*
 * ((, )) -> 10+5+5..
 * 
 */

