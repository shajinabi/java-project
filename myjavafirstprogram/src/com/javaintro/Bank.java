package com.javaintro;

public class Bank {
	static int sno=135760;
	String name;
	int mobile_no;
	int balance;
	int account_no;
	{
		sno++;
		account_no=sno;
	}
	

	public static void main(String[] args) {
		Bank customer=new Bank();
		 int sno=135760;
		customer.name="Rajyalakshmi";
		customer.mobile_no=630207;
		customer.balance=0;
		customer.disply();
		
		Bank customer1=new Bank();
		int sno1=1357;
		customer1.name="lakshmi";
		customer1.mobile_no=63020;
		customer.balance=0;
		customer1.disply();
		
		Bank customer2=new Bank();
		int sno2=135;
		customer2.name="kshmi";
		customer2.mobile_no=6302;
		customer.balance=0;
		customer2.disply();
		
		
	}
void disply(){
	

System.out.println("name:"+name);
System.out.println("mobile_no:"+mobile_no);
System.out.println("balance:"+balance);
System.out.println("account_no:"+ account_no);
}
}