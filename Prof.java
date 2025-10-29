import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;

public class Prof {
	public static double getAvg(ArrayList<Double> grades) {
		int totalOfGrades = 0;
		for (double grade : grades) {
			totalOfGrades += (double) grade;
		}
		return Math.floor(totalOfGrades / grades.size()*10) / 10;	
	}
	
	public static double getMin(ArrayList<Double> grades) {
		return Collections.min(grades);
	}
	
	
	public static double getMax(ArrayList<Double> grades) {
		return Collections.max(grades);
	}
	
	public static String printStudentData(String studentName, ArrayList<Double> studentGrades) {
		return "La plus grande note : " + getMin(studentGrades) + "\n"
		+ "La plus petite note : " + getMax(studentGrades) + "\n"
		+ "La moyenne : "+getAvg(studentGrades);
	}
	
	
	public static void getStudentData(Map<String, ArrayList<Double>> studentsList) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Inserer un nom d'eleve");
		Map.Entry<String, ArrayList<Double>> desiredStudent = null; 
		String studentName = scanner.nextLine();
		
		for(Map.Entry<String, ArrayList<Double>> stdnt : Main.students.entrySet()) {
			if(stdnt.getKey().equals(studentName)){
				//set key
				desiredStudent = new AbstractMap.SimpleEntry<String, ArrayList<Double>>(stdnt.getKey(), stdnt.getValue());
				//set value
			}
		}
		//check student is present
		if(desiredStudent != null) {
			System.out.println("Eleve " + desiredStudent.getKey());
			System.out.println("Notes : " + desiredStudent.getValue());
			System.out.println(Prof.printStudentData(desiredStudent.getKey(), desiredStudent.getValue()));
		}
	}
}

