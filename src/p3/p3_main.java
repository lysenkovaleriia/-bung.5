package p3;

public class p3_main {
public static void main(String[] args) {
	
	int [] [] matrix = {
			
			{1,2,3},
			{4,5,6},
			{7,8,9},
			};
System.out.println("ausgabe nach (a):");
	for (int i = 0; i < 3; i++) {
		for( int j = 0 ; j < 3; j++) {
			matrix[i][j] = matrix[i][j] + 1;
			System.out.println(matrix[i][j] + "");
			
		}
		System.out.println();
		}
		System.out.println();
		
		int summe = 0;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				summe += matrix[i][j];
				
			}
		}
System.out.println("ausgabe nach (b):");
System.out.println("summe der elemente:" + summe);
System.out.println();


int[ ][ ] rotated = new int [3][3];
for (int i = 0 ; i < 3; i++) {
for (int j = 0 ; j < 3; j++) {
	rotated[j][2 - i] = matrix[i][j];
}
}
System.out.println("ausgabe nach (c):");
for (int i = 0 ; i < 3; i++) {
for (int j = 0 ; j < 3; j++) {
	System.out.println(rotated[i][j] + "");
	
}
System.out.println();


}
}
}

