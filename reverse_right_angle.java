package pattern;

import java.util.Scanner;

public class reverse_right_angle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		for(int i=1;i<=rows;i++) {
			for(int j=1;j<=rows-i+1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
