package com.pack10.reverse.string.java_8;

import java.util.stream.IntStream;

public class PrimeNumbers {
public static void main(String[] args) {
	IntStream.range(0, 20).filter(eachNum->IntStream.rangeClosed(2, (int)Math.sqrt(eachNum)).allMatch(n->eachNum%n!=0)).forEach(i->System.out.println(i));
	
	//IntStream.range(0, 20).filter(eachNUmm->IntStream.rangeClosed(3,(int)Math.sqrt(eachNUmm)).allMatch(j->eachNumm%j!=0)).forEach(eachPrime->System.out.println(eachPrime));


}
}

