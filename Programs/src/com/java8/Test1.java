package com.java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Test1
{
	public static void main(String[] args) 
	{
		Predicate<Integer> predicate = e->e%2==0;
		System.out.println(predicate.test(5));
		
		Supplier<String> supplier = ()->"hello";
		System.out.println(supplier.get());
		
		Consumer<Integer> consumer = e->System.out.println(e);
		consumer.accept(10);
		
		Function<Integer, Integer> function = n->n+2;
		System.out.println(function.apply(10));
		
		Predicate<Integer> predicate2=e->e%2==0;
		System.out.println(predicate2.test(9));
		
		Supplier<String> supplier2 = ()->"gudu";
		System.out.println(supplier2.get());
		
		
	}

}
