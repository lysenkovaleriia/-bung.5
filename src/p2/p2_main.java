package p2;

public class p2_main {
	public static void main(String[] args) {
		int[] numbers = {1,-8000,5};
		int max = 10;
		int minIndex = 5;
		
		max = numbers[0];
		minIndex = 0;
		
		
		
		for (int i = 1; i < numbers.length; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
				minIndex = i;
				
			}
		}
		
System.out.println("MAximaler Wert:" + max);
System.out.println("kleinster Inderx des maximalen Werts:" + minIndex);

	}
}
 