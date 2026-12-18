import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		int[] amount = new int[n];
		int result=0;
		
		for(int i=0;i<n;i++) {
			int[] dice=new int[7];
			
			StringTokenizer st=new StringTokenizer(br.readLine());
			
			for(int k=0;k<3;k++) {
				int idx=Integer.parseInt(st.nextToken());
				dice[idx]++;
			}
			
			int idx=0;
			int max=0;
			for(int j=1;j<=6;j++) {
				if(dice[j]>=max) {
					max=dice[j];
					idx=j;
				}
			}
			
			if(max==3) {
				result=10000+idx*1000;
			}
			else if(max==2) {
				result=1000+idx*100;
			}
			else {
				result=idx*100;
			}
			
			amount[i]=result;
		}
		
		Arrays.sort(amount);
		System.out.println(amount[n-1]);
	}
}

/*
 * int[n]: n명의 상금
 * int[7]: 각 주사위 눈 개수  
 */

