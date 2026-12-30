import java.util.*;
import java.io.*;
import java.math.*;

public class Main {


	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken()); // 기차 수 
		int m = Integer.parseInt(st.nextToken()); // 명령 수
		
		boolean[][] trains= new boolean[n+1][21];
		
		while(m-->0) {
			st = new StringTokenizer(br.readLine());
			int command = Integer.parseInt(st.nextToken());
			int train = Integer.parseInt(st.nextToken());
			
			switch(command) {
			case 1:
				int x = Integer.parseInt(st.nextToken());
				trains[train][x]=true;
				break;
			case 2:
				x = Integer.parseInt(st.nextToken());
				trains[train][x]=false;
				break;
				
			case 3:
				for(int i=20;i>=2;i--) {
					trains[train][i]=trains[train][i-1];
				}
				trains[train][1] = false;
				break;
				
			case 4:
				for(int i=1;i<20;i++) {
					trains[train][i]=trains[train][i+1];
				}
				trains[train][20] = false;
				break;
			}
		}
		
		Set<String> set=new HashSet<>();
		
		for(int i=1;i<=n;i++) {
			StringBuilder sb=new StringBuilder();
			
			for(int j=1;j<21;j++) {
				sb.append(trains[i][j]);
			}
			
			set.add(sb.toString());
		}
		
		System.out.println(set.size());
	}
}

/*


 

 */
