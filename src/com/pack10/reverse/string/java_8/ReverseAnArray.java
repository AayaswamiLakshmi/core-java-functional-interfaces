package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.Collections;

import java.util.stream.Collectors;

public class ReverseAnArray {
	public static void main(String[] args) {
		Integer[] array = { 1, 2, 3, 4, 5 };
        Integer[] reversedarray = Arrays.stream(array).collect(Collectors.collectingAndThen(Collectors.toList(), i->{
        	Collections.reverse(i);
        	return i;
        })).toArray(Integer[]::new);
        Arrays.stream(reversedarray).forEach(System.out::println);

	}
}
