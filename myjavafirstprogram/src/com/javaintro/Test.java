package com.javaintro;

public class Test {
	String studentname="Rajyalakshmi";
	int studentid=2345;
	int studentage=20;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("final method started");
	}
	
	
	void scope() {
		
		Test t4 = new Test();
		
	}

	public static void main(String[] args) {
	System.out.println("main method started");
		Test t1 = new Test();
		Test t2 = new Test();
		Test t3 = new Test();
		t1=null;
		t1=t2;
		t3.studentid=2345;
		
		new Test();// anonymous
		
		
		System.gc();
		
		
	
		
	}

}