import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); 
		
		StringTokenizer st;
		
		int[][] meetings=new int[n][2];
		
		for(int i=0;i<n;i++) {
			st = new StringTokenizer(br.readLine());
			meetings[i][0]=Integer.parseInt(st.nextToken());
			meetings[i][1]=Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(meetings,(m1,m2)->{
			if(m1[1]!=m2[1]) return m1[1]-m2[1];
			return m1[0]-m2[0];
		});
		
		int count=1;
		int now=meetings[0][1];
		
		for(int i=1;i<n;i++) {
			if(meetings[i][0] >= now) {
				count++;
				now=meetings[i][1];
			}
		}  
		
		System.out.println(count);
	}
}

/*


 

 */
