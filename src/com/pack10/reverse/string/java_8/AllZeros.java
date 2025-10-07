package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AllZeros {
public static void main(String[] args) {
	
	List<Integer> list = Arrays.asList(1,0,2,0,3,0,4,0);
	List<Integer> listOfIntegers = Stream.concat(list.stream().filter(n->n!=0), list.stream().filter(n->n==0)).collect(Collectors.toList());
	System.out.println(listOfIntegers);
}
}
