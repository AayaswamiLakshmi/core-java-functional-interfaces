package com.pack10.reverse.string.java_8;

import java.util.Arrays;

public class CountOfWords {
public static void main(String[] args) {
	String word="pacific ocean";
	
	long count = Arrays.stream(word.split(" ")).count();
	System.out.println(count);
}
}
