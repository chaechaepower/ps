import java.util.*;
import java.math.*;
import java.io.*;


class Solution {
	public boolean solution(String[] phone_book) {
		Arrays.sort(phone_book);
        
        for(int i=0;i<phone_book.length-1;i++){
            if(phone_book[i+1].startsWith(phone_book[i])){
                return false;
            }
        }
        
		return true;
	}
}


/*
길이 오름차순
작은거부터 큰거 하나씩 확인
startsWith
*/
