package h3;

public class h3_main {
public static void main(String[] args) {
int [ ][ ] einheiten = {
		{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
		{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}
		};
int input = 6279;
int rest = input;

for ( int i = 0; i < einheiten[0].length; i++) {
	int wert = einheiten[0][i];
	if (rest >= wert) {
		einheiten[1][i] = rest / wert;
		rest = rest % wert;
	}	
	}
System.out.println("Input:" + input + "Cent");
System.out.println("\n<<Werte:");
for (int w : einheiten[0]) {
	System.out.print(w + " ");
}
System.out.println("\n\nStückzahlen:");
for ( int s : einheiten[1]) {
	System.out.println(s +" ");
}
}
}