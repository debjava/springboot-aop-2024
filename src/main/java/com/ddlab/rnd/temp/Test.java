package com.ddlab.rnd.temp;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

public class Test {

	public static void main(String[] args) {
		Calculator calculator = new RealCalculator();
		InvocationHandler handler = ((proxy, method, arguments) ->  {
			System.out.println("Doing something before calculation ...");
			Object obj = method.invoke(calculator, arguments);
			System.out.println("Invoking ...");
			System.out.println("Doing something after calculation ...");
			return obj;
		});
		
		Calculator calc = (Calculator) Proxy.newProxyInstance(calculator.getClass().getClassLoader(),
				calculator.getClass().getInterfaces(), handler);
		int val = calc.calculate(10,5);
		System.out.println(val);
	}

}
