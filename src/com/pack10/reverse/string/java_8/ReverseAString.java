package com.pack10.reverse.string.java_8;

public class ReverseAString {
public static void main(String[] args) {
	String input="samsung";
	String reduce1 = input.chars().mapToObj(ch->(char)ch).reduce("",(c,s)->s+c, (s1,s2) -> s2+s1);
	System.out.println(reduce1);
	
	
	
}
}
