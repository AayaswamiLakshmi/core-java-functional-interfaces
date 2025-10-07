package com.pack10.reverse.string.java_8;

import java.util.Arrays;

public class FindingMissingArray {
public static void main(String[] args) {
	int[] arr= {1,2,4,5};
	int n=arr.length+1;
	int sum=n*(n+1)/2;
	int totalSum=Arrays.stream(arr).sum();
	System.out.println(sum-totalSum);
}
}
