package model;

import java.util.Scanner;

public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("1 Benutzer erstellen");
		System.out.println("2 Benutzer auswählen");
		System.out.println("3 programm beenden");
		Scanner scan = new Scanner(System.in);
		while (true) {
			int zahl = scan.nextInt();
			if (zahl == 1) {
				System.out.println("benutzer erstellt");
			} else if (zahl == 2) {
				System.out.println("user ausgewählt");
			} else if (zahl == 3) {
				System.out.println("programm wird beendet");
				break;
	}

}
}
}