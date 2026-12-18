import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());

		String x = st.nextToken();
		String y = st.nextToken();
		
		int result = rev(String.valueOf(rev(x)+rev(y)));
		System.out.println(result);
	}
	
	private static int rev(String x) {
		StringBuilder sb=new StringBuilder();
		
		for(int i=x.length()-1;i>=0;i--) {
			if(sb.length()==0 && x.charAt(i)=='0') continue;
			sb.append(x.charAt(i));
		}
		
		return Integer.parseInt(sb.toString());
	}
}

/*
 * 
 */

