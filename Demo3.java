
public class Demo3 {

	public static void main(String[] args) {
		int[][] num = new int[2][3];
		int k=1;
		for(int r=0;r<2;r++) {
			for(int c=0;c<3;c++) {
				num[r][c] = k++;
				System.out.print(num[r][c]+ " ");
			}
			System.out.println();
		}
		
		

	}

}
