package h2;

public class h2_main {
public static void main(String[] args) {
	int n = 299;
	int digits = 0;
	int[] a = new int[9];
	if (n == 0) {
		digits = 1;
} else {
	int temp = n;
	while (temp > 0) {
		digits++;
		temp/= 10;
}
}

	int index = 8;
	int temp = n;
	  
	
	while (temp > 0) {
		a[index] = temp % 10;
		temp /=10;
		index--;
		}
	
	System.out.println("digits =" + digits);
	System.out.println("Array a:");
	for (int value : a)
		System.out.println(value + "");
	
	
}
}

