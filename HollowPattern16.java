package patternprinting;

import java.util.Scanner;

public class HollowPattern16 {
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		for(int i=1;i<=2*n-1;i++)
		{
			for(int j=1;j<=2*n-1;j++)
			{
				if(i==j||i+j==2*n||j==n||i==n)
					System.out.print("*"+" ");
				else
					System.out.print(" "+" ");
			}
			System.out.println();
		}
		sc.close();
}
}
