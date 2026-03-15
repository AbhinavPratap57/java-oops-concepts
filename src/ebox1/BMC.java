package ebox1;

import java.util.Scanner;

public class BMC {

	public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      System.out.println("-------19/01/26------------");
      System.out.println("Main Start");
      System.out.println("Enter the number = ");
      int n=sc.nextInt();
      
      String str="Abhinav";
      int[] arr= {23,43,54,45,6,67,46};
      try {
          System.out.println(arr[n]);
      System.out.println(str.charAt(n));
      System.out.println(24/n);
      System.out.println(arr[n]);
      }catch(ArrayIndexOutOfBoundsException a2) {
    	  System.out.println("Array Index Out Of Bounds Exception ");
      }
      catch(StringIndexOutOfBoundsException s1) {
    	  System.out.println("Index Out Of Bounds Exception");
      }catch(ArithmeticException a1) {
    	  System.out.println("Arithmetic Exception ");
      }
      System.out.println("Main End");
      
	}

}
