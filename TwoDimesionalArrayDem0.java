
public class TwoDimesionalArrayDem0 {

	public static void main(String[] args) {
		
		
		int[][] num = new int[2][2];
		
		for(int r=0,k=1;r<2;r++) {
			for(int c=0;c<2;c++) {
				num[r][c] = k++;// [0][0]--->1 [0][1]--->2 [1][0]---->3,,,,,[1][1] ...4
			}
		}
		
		for(int r=0,k=1;r<2;r++) {
			
			
			for(int c=0;c<2;c++) {
				System.out.print(" ["+num[r][c]+"]  ");
			}
			System.out.println();
		}
		
		
	}

}
