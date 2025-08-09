package java_8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@FunctionalInterface
interface Calculator{
	int calculator(int a, int b);
}
public class Operators {
	public static void main(String[] args) {
		Calculator add=(a,b)->a+b;
		Calculator divide=(a,b)->a/b;
			 
		System.out.println(add.calculator(20, 30));
		System.out.println(divide.calculator(10, 10));
		
		

		
}
}
