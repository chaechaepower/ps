import java.util.*;
import java.io.*;
import java.math.*;

public class Main {


	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken()); // 기차 수 
		int m = Integer.parseInt(st.nextToken()); // 명령 수
		
		int[] trains= new int[n+1];
		
		while(m-->0) {
			st = new StringTokenizer(br.readLine());
			int command = Integer.parseInt(st.nextToken());
			int train = Integer.parseInt(st.nextToken());
			
			switch(command) {
			case 1:
				int x = Integer.parseInt(st.nextToken());
				trains[train] |= 1<<(x-1);
				break;
			case 2:
				x = Integer.parseInt(st.nextToken());
				trains[train] &= ~(1<<(x-1));
				break;
			case 3:
				trains[train]<<=1;
				trains[train] &= (1 << 20) - 1;
				break;
			case 4:
				trains[train] >>= 1;
			}
		}
		
		Set<Integer> set=new HashSet<>();
		
		for(int i=1;i<=n;i++) {
			set.add(trains[i]);
		}
		
		System.out.println(set.size());
	}
}

/*


 

 */
