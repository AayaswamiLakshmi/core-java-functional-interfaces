package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class PartitionOfNumbers {
public static void main(String[] args) {
	
	
	List<Integer> asList = Arrays.asList(1,2,3,4,5);
	Map<Boolean, List<Integer>> collect = asList.stream().collect(Collectors.partitioningBy(n->n%2==0));
	
}
}
