package com.pack10.reverse.string.java_8;

import java.util.stream.IntStream;

public class Palindrome {
public static void main(String[] args) {
	String word="madam";
	
	IntStream.range(0,word.length()/2).allMatch(i->word.charAt(i)==word.charAt(word.length()/2-i-1));
	
	
	String name="malyalam";
	
	IntStream.range(0, name.length()/2).allMatch(i->word.charAt(i)==word.charAt(word.length()-i-1));
}
}
