package com.pack10.reverse.string.java_8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatternAList {
public static void main(String[] args) {
	List<String> list1=Arrays.asList("jhon","allen");
	List<String> list2=Arrays.asList("costine","Kristofer");
	
	List<List<String>> list3=Arrays.asList(list1,list2);
	System.out.println(list3);
	
	List<String> finalList = list3.stream().flatMap(List::stream).collect(Collectors.toList());
	System.out.println(finalList);
}
}
