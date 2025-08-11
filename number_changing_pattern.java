package pattern;

import java.util.Scanner;

public class number_changing_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int num=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num+ " ");
				num++;
			}
			System.out.println();
		}

	}

}
