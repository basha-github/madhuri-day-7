import java.util.Scanner;

public class MatrixAddition {

	public static void main(String[] args) {
		
		int ra=2,ca=2;
		int rb=2,cb=2;
		
		int[][] a = new int[ra][ca];
		int[][] b = new int[rb][cb];
		
		int[][] res;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A Matrix elements");
		for(int r =0;r<ra;r++) {
			System.out.println("enter "+(r+1)+" row elements");// enter 1  row elements
			for(int c=0;c<ca;c++) {
				a[r][c]=sc.nextInt();// a[0][0]---10....a[0][1]... 20...a[1][0]...30
				// a[1][1]
			}
		}
		System.out.println("enter B Matrix elements");
		for(int r =0;r<rb;r++) {
			System.out.println("enter "+(r+1)+" row elements");// enter 1  row elements
			for(int c=0;c<cb;c++) {
				b[r][c]=sc.nextInt();// a[0][0]---10....a[0][1]... 20...a[1][0]...30
				// a[1][1]
			}
		}
		
		if(ra == rb && ca == cb) {
			res = new int[ra][cb];
			
			for(int r =0;r<ra;r++) {
				for(int c=0;c<cb;c++) {
					res[r][c] = a[r][c]+b[r][c];
					System.out.print(res[r][c]+" ");
				}
				System.out.println();
			}
		}
		
		

	}

}
