package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;


public class MinAndMax {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(4,10,11,3,20,50,25,46,56,4);
	
	Integer maxNumber = list.stream().max((i1,i2)->i1.compareTo(i2)).get();
	Integer minNumber = list.stream().min((i1,i2)->i1.compareTo(i2)).get();
	System.out.println(maxNumber+ " " + minNumber);
}
}
