package practice;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PracticeCoreJava {
		public static void main(String[] args) throws IOException {
		/*
		 * int a=10; int b=14; boolean d= (b>a)?true:false; 						//ternary loop
		 * System.out.println(d); a=a-120; System.out.println(a);
		 */
		// ------------------------------------********---------------------------------------
		/*
		 * int a=150; int b=0; int c=0; if (a>100) { b=200; c=100; } int d=b+c;
		 * System.out.println(d);
		 */
		// ---------------------------------*******-------------------------------------------
		/*
		 * int a=40; switch (a%2) { case 1: System.out.println("one");break; case 2:
		 * 																					//switch condition System.out.println("three");break;
		 * 
		 * case 5: System.out.println("two");break; case 0:
		 * System.out.println("pass");break; }
		 */

		// -----------------------------------*******----------------------------------------

		/*
		 * int a = 2; int b = 4; System.out.println(a += 3 + b++);
		 * System.out.println(a); System.out.println(a + b);
		 */
		// ---------------------------------*************---------------------
		/*
		 * int code =1; while (code<10) { 																	//while loop practice
		 * System.out.println("hi "+code);
		 * 
		 * code=code+1; }
		 */
		// -------------------------------**********---------------------------
		/*
		 * int n=20; do { System.out.println(n); 												//do while practice n++; }while(n>30);
		 */
		// ----------------------------*********--------------------------------

		/*
		 * int i=0;
		 * 
		 * for(;i<=100;i++) { 																					// for loop condition 
		 * if(i%2==0) { System.out.println(i);
		 * } else { System.out.println("hi"); } }
		 * 
		 * //----------------------------*********---------------------------------
		 * 
		 * 
		 * 
		 * 
		 * 
		 * /*int[] nums=new int [10]; int r=0; for(int n:nums) { //"Arrays" nums[n]=r;
		 * r++; System.out.println(r);
		 * 
		 * } System.out.println("the length of array is "+nums.length);
		 * 
		 * 
		 * char c='A'; double e=(double)c; //typecasting System.out.println(e);
		 * 
		 */

		int nums[] = { 1, 45, -78, -1, 2, 89, -100 };
		for (int i = 0; i < nums.length; i++)
			System.out.print(nums[i] + "  ");
		// Sorting Begins
		for (int i = 0; i < nums.length - 1; i++) {
			for (int j = i + 1; j < nums.length; j++) {									//sorting numberrs
				if (nums[i] < nums[j]) {
					int temp = nums[i];
					nums[i] = nums[j];
					nums[j] = temp;
				}
			}
		}
		System.out.println();
		for (int i = 0; i < nums.length; i++)
			System.out.print(nums[i] + "  ");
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
//		v.add(5);														//vector example in collection frame work
//		System.out.println(v.capacity());
//		System.out.println(v.get(0));
//	v.clear();
//	System.out.println(v);

//--------------------------------------------------******---------------------------------------------------------------------------------

		// String str=new String("Sai kiran");
		//String str1 = "sai kiran"; 	
		//String response ="";																		// strings examples
		// System.out.println(str);

		// System.out.println(str.endsWith("n"));
		// str1.isBlank();
		// System.out.println(str1);
//		for(int i=str1.length()-1;i>=0;i--) {
//			response.concat(String.valueOf(str1.charAt(i)));									//palaondrome
//			
//																					
//		}
//		response+=str1.toUpperCase();
//		System.out.println(response);
		//----------------------------------------******************-------------------------------------------------------------------
//		int a=10;
//		int b=0;
//		try {
//			int c=a/b;																						//exception 
//		} catch (ArithmeticException | NullPointerException| ArrayIndexOutOfBoundsException  e) {
//			System.out.println(e);
//			
//		}
//--------------------------------------------********************-----------------------------------------------------------------------
		
//		String str1="21";
//		String str2="12";														
//		int a=Integer.parseInt(str1);													// objecr wrappers Examples
//		System.out.println(a+25);
		
//		File f= new File("C:\\Users\\bsaik\\OneDrive\\Dokumen\\cover letter.docx");			// file 
//		System.out.println(f.length());
//		System.out.println(f.toString());
//		
		
//		FileReader fR=new FileReader("C:\\Users\\bsaik\\OneDrive\\Dokumen\\cover letter.docx");
//		int Ch;
//		while((Ch=fR.read())!=-1) {																				//file Reader
//			System.out.print((char)Ch);
//			
//		}
		
//		File f=new File("C:\\Users\\bsaik\\OneDrive\\Dokumen\\hello.txt");
//		
//		try(FileWriter fw= new FileWriter(f,true);Scanner scan= new Scanner(System.in);){
//			while(true) {
//				System.out.print("enter the value: ");
//				String line =scan.nextLine();												// to create the custom file and we can write the text on this
//				if(line.equalsIgnoreCase("quite")||(line.equalsIgnoreCase("Exit"))) break;
//				fw.write(line+"\n");
//			
//			}
//			
//		}catch (Exception e) {
//			// TODO: handle exception
//			System.out.println(e.getMessage());
//		}
		
		//----------------------------------------**************------------------------------------------------------------------------------------------------
		
		
											// COLLECTIONS
		
		
//		ArrayList arr= new ArrayList();
//		arr.add(0,2);
//		arr.add(0,5);																		//ArrayList
//		arr.add(new Double(2.0));
//		System.out.println(arr.get(2));
//		for (Object ob: arr) {
//			System.out.println(ob);
//		}
		
//		List<String>names= new <String>();
//		try(Scanner scan =new Scanner(System.in)){
//				
//				while(true) {
//					System.out.print("enter the name");
//					String name= scan.next();
//					names.add(name);
////					System.out.println(name);
//					if(name.equalsIgnoreCase("exit"))break;
//					
//				}
//				for(String name:names) { System.out.println(name);
//				}
//		}catch (Exception e) {
//			// TODO: handle exception
//			System.out.println(e.getMessage());
//		}
		

		
//		        List<String> names = new ArrayList<>();
//		        try (Scanner scan = new Scanner(System.in)) {
//		            System.out.println("Enter names (type 'exit' to finish):");
//		            while (true) {
//		                String name = scan.nextLine();
//		                if (name.equalsIgnoreCase("exit")) {
//		                    break; // exit the loop
//		                }
//		                names.add(name);
//		            }
//		            for (String name : names) {
//		                System.out.println(name);
//		            }
//		        } catch (Exception e) {
//		            System.out.println(e.getMessage());
//
////		}
//		Map<Integer, String> m= new HashMap();
//		m.put(1, "sai");
//		m.put(2, "kiran");															// MAP examples 
//		System.out.println(m);
//		
}

	

		
		
	}


