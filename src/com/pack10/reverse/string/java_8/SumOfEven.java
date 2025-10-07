package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class SumOfEven {
public static void main(String[] args) {
	List<Integer> sumOfEven = Arrays.asList(1,2,3,4,5);
	IntStream number = sumOfEven.stream().filter(n->n%2==0).mapToInt(n->n);
	System.out.println(number);
}
}
