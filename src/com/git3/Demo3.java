package com.git3;

public class Demo3 {
	public static void main(String[] args) {
		String s = "aabbaa";
		String rev = "";
		for(int i=s.length()-1;i>=0;i--) {
			rev+= s.charAt(i);
		}
		if(s.equals(rev)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
	}

}
