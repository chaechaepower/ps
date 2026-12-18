import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String str;
		
		while ((str = br.readLine()) != null) {
			int[] cnt = new int[4]; // 소 대 숫 공 
			
			for(int i=0;i<str.length();i++) {
				char ch = str.charAt(i);
				
				if(ch>='a' && ch<='z') {
					cnt[0]++;
				}
				else if(ch>='A' && ch<='Z') {
					cnt[1]++;
				}
				else if(ch>='0' && ch<='9') {
					cnt[2]++;
				}
				else {
					cnt[3]++;
				}
			}
			
			System.out.println(cnt[0]+" "+cnt[1]+" "+cnt[2]+" "+cnt[3]);
		}
	}
}

/*
 * 
 */

