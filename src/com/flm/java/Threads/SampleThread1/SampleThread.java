package com.flm.java.Threads.SampleThread1;

import java.util.List;

import javax.management.RuntimeErrorException;

public  class SampleThread extends Thread {

	@Override
	public void run() {
		for(int i =0;i<=10;i++) {
			System.out.println(Thread.currentThread().getName()+"...."+i);
		}
	}
	
	
		
//		int arr[]= {1,8,7,9,5,4,6,7};
//		for(int i=1;i<arr.length;i++) {
//			int key=arr[i];
//			int j=i-1;
//			while (j>=0 &&arr[j]>key) {						//sorting of numbers in selection method
//				arr[j+1]=arr[j];
//				j--;
//			}
//			arr[j+1]=key;
//		}
//		for(int num:arr) {
//			System.out.print(num+" ");
//		}
		
		
		
//		Vector v=new Vector();
//		v.add(1);
//		v.add(0,"sai");
//		v.add(5);
//		System.out.println(v.capacity());
//		System.out.println(v.get(0));
//	v.clear();
//	System.out.println(v);
		

		
		
//		private int amount;
//		
//		public void deposit(int amount) throws RuntimeException{
//			this.amount=this.amount+amount;
//			if(this.amount+amount>=500) {
//				System.out.println(this.amount=this.amount-amount);
//			}
//			else {
//				throw new RuntimeException("no funds");
//			}
//		}
	
	
		
		
	}
		

	
	
	
	
	


