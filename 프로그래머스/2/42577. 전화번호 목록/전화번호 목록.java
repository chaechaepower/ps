import java.util.*;
import java.math.*;
import java.io.*;


class Solution {
	public boolean solution(String[] phone_book) {
		Set<String> set = new HashSet<>();
        
        for(String str:phone_book){
            set.add(str);
        }
        
        for(String str: phone_book){
            for(int i=1;i<str.length();i++){
                if(set.contains(str.substring(0,i))){
                    return false;
                }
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
