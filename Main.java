import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
	public static Map<String, ArrayList<Double>> students;
	static boolean choose;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//create students list
		students = new HashMap<>();
		choose = true;
		
		//add students
		students.put("Jean-Pierre", new ArrayList<Double>(Arrays.asList(17.0, 12.0, 15.0, 8.0, 19.0, 14.0, 11.0, 10.0, 16.0)));
		students.put("Marie-Claire", new ArrayList<Double>(Arrays.asList(14.0, 18.0, 9.0, 13.0, 15.0, 12.0, 16.0, 10.0, 11.0)));
		students.put("Luc", new ArrayList<Double>(Arrays.asList(11.0, 13.0, 17.0, 8.0, 12.0, 14.0, 9.0, 15.0, 10.0)));
		students.put("Sophie", new ArrayList<Double>(Arrays.asList(20.0, 18.0, 17.0, 16.0, 15.0, 14.0, 13.0, 12.0, 11.0)));
		students.put("Julien", new ArrayList<Double>(Arrays.asList(9.0, 12.0, 14.0, 15.0, 17.0, 11.0, 16.0, 10.0, 13.0)));
		students.put("Claire", new ArrayList<Double>(Arrays.asList(13.0, 14.0, 12.0, 15.0, 16.0, 11.0, 18.0, 9.0, 17.0)));
		students.put("Louis", new ArrayList<Double>(Arrays.asList(10.0, 15.0, 13.0, 12.0, 11.0, 14.0, 16.0, 9.0, 18.0)));
		
		Scanner scanner = new Scanner(System.in);
		while(choose) {
			System.out.println("------------------------------------------\n"
					+"1 . Afficher la liste d'eleves de A a Z.\n"
					+ "2 . Afficher la liste d'eleves de Z a A.\n"
					+ "3 . chercher un eleve\n"
					+ "Autre : Sortir\n"
					+ "------------------------------------------");
			if(scanner.hasNextInt()) {
				int chosenOption = scanner.nextInt();
				switch(chosenOption) {
				case 1:
					printAZ(students);
					break;
				case 2:
					printZA(students);
					break;
				case 3:
					Prof.getStudentData(students);
					break;
				default:
					System.out.println("Inserer une des options");
					break;
				}
			}
			else {
				System.out.println("Inserer une valeur valide");
				choose = false;
				scanner.close();
			}
		}
	}
	public static void printAZ(Map<String, ArrayList<Double>> studentsList){
		//order A to Z
		Map<String, ArrayList<Double>> sortedAtoZ = new TreeMap<>(studentsList);
		for (Map.Entry<String, ArrayList<Double>> entry : sortedAtoZ.entrySet()) {
		    System.out.println(entry.getKey() + " → " + entry.getValue());
		}
	}
	public static void printZA(Map<String, ArrayList<Double>> studentsList) {
		//order Z to A
		Map<String, ArrayList<Double>> sortedZtoA = new TreeMap<>(Collections.reverseOrder());
		sortedZtoA.putAll(studentsList);
		for(Map.Entry<String, ArrayList<Double>> entry : sortedZtoA.entrySet()) {
			System.out.println(entry.getKey() + " → "+ entry.getValue());
		}		
	}
}