package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;

public class HighestNumber {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(4,10,11,3,20,50,25,46,56,4);
	//Integer firstHighest = list.stream().sorted((i1,i2)->-i1.compareTo(i2)).skip(0).findFirst().orElse(null);
	//System.out.println(firstHighest);
	
	
	Integer secondHighest = list.stream().sorted((i1,i2)->-i1.compareTo(i2)).skip(1).findAny().orElse(null);
	System.out.println(secondHighest);
}
}
