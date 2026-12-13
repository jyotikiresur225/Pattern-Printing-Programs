package patternprinting;

import java.util.Scanner;

public class NumberedPattern5 {
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			int a=5;
			
			for(int j=1;j<=n;j++)
			{
				if(i+j>=n+1)
					System.out.print(a--+" ");
				else
					System.out.print(" "+" ");
			}
			System.out.println();
		}
		sc.close();
}
}
