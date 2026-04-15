package com.flm.java.Threads.SampleThread1;

public class TestException {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
SampleThread nag=new SampleThread();
	nag.start();
	
SampleThread t2=new SampleThread();					// there is two types of create thread classes by extend of thread and implements of runnable
													// we need to call start() method only in threads
	t2.start();



}
}