import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		Queue<Integer> queue = new LinkedList<>();
		for(int i=1;i<=n;i++) queue.offer(i);
		
		List<Integer> list = new ArrayList<>();
		
		for(int i=0;i<n-1;i++) {
			list.add(queue.poll());
			int now = queue.poll();
			queue.offer(now);
		}
		
		for(int i=0;i<n-1;i++) {
			System.out.print(list.get(i)+" ");
		}
		System.out.println(queue.poll());
	}
}

/*
 * 젤 앞에 있는거 버린다 -> poll
 * 젤 앞에 있는거 맨 뒤로 -> poll, offer
 */

