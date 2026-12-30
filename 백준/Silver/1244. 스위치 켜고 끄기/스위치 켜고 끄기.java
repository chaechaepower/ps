import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static int n;
	static int[] switches;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine()); // 스위치 개수

		StringTokenizer st = new StringTokenizer(br.readLine());

		switches = new int[n + 1];

		for (int i = 1; i < n + 1; i++) {
			switches[i] = Integer.parseInt(st.nextToken());
		}

		int students = Integer.parseInt(br.readLine());

		for (int i = 0; i < students; i++) {
			st = new StringTokenizer(br.readLine());
			int gen = Integer.parseInt(st.nextToken());
			int num = Integer.parseInt(st.nextToken());

			if (gen == 1) {
				toggleByMan(num);
			} else {
				toggleByWoman(num);
			}
		}

		// 20개씩 출력
		for(int i=1;i<=n;i++) {
			System.out.print(switches[i]+" ");
			
			if(i%20==0) {
				System.out.println();
			}
		}
	}

	private static void toggleByWoman(int num) {
		int diff=1;
		switches[num] = switches[num] == 0 ? 1 : 0;
		
		while(diff<=n/2) {
			int left=num-diff;
			int right=num+diff;
			
			if(left<=0 || right>n) {
				diff--;
				break;
			}
			
			if(switches[left]!=switches[right]) {
				diff--;
				break;
			}
			
			switches[left] = switches[left] == 0 ? 1 : 0;
			switches[right] = switches[right] == 0 ? 1 : 0;
			diff++;
		}
	}

	private static void toggleByMan(int num) {
		for (int i = num; i <= n; i += num) {
			switches[i] = switches[i] == 0 ? 1 : 0;
		}
	}
}

/*
 
 

 */
