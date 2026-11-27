package UIorController;

import java.io.IOException;

import java.util.*;

import BusinessLogic.ServiceGrade;
import EntityOrDTO.GradeModel;
import RepositoryOrDataAccess.GradeFileService;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		String ans = "";

		do {
			GradeModel model =

					ServiceGrade.studentProfile(scanner);

			ServiceGrade.readHowManyGrade(model, scanner);

			double average = ServiceGrade.calculateTotalAvg(model);

			System.out.println("Average Grade: " + average);

			char letterGrade = ServiceGrade.calculateAvgGrade(average);

			System.out.println("Letter Grade: " + letterGrade);

			try {
				GradeFileService.saveResult(model, average, letterGrade);

				System.out.println("Result saved to grade_history.txt");

			} catch (IOException e) {
				System.out.println("Cannot save file : " + e.getMessage());
			}

			System.out.print("Do you want to continue (y/n)? ");
			ans = scanner.nextLine().trim();

		} while (ans.equalsIgnoreCase("y"));

		try {

			System.out.println("\n--- Grade History ---");

			GradeFileService.showHistory();
		} catch (IOException e) {

			System.out.println("No saved history yet." + e.getMessage());

		}

	}

}
