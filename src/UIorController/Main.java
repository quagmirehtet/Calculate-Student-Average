package UIorController;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import BusinessLogic.ServiceGrade;
import EntityOrDTO.GradeModel;
import RepositoryOrDataAccess.GradeFileService;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		String ans = "";

		int choice = 0;

		char letterGrade;

		GradeModel model;

		do {

			System.out.println(
					"1. Calculate student's Grade. \n2. View Student Record File.\n3. Search Student By ID. \n4. Search Student By Name \n5. Max Average Student \n6. Exit program");

			System.out.println("Choice option between 1 to 6 :");
			choice = Integer.parseInt(scanner.nextLine());

			if (choice == 1) {

				while (true) {
					try {
						System.out.print("Enter Student ID: ");
						int stuId = Integer.parseInt(scanner.nextLine().trim());

						String stuName;
						while (true) {

							System.out.print("Enter Student Name: ");
							stuName = scanner.nextLine().trim();
							if (!stuName.isBlank() || stuName.matches("[a-zA-z\\s]+")) {

								System.out.println("Invalid Input. Please enter student's name.");
								
								continue;

							}  
							
							break;

						}

						model = new GradeModel(stuId, stuName);

						int numberOfGrade = 0;

						while (true) {
							try {
								System.out.print("How many grades (1 to 5)? ");
								numberOfGrade = scanner.nextInt();
								scanner.nextLine();

								if (numberOfGrade < 1 || numberOfGrade > 5) {
									System.out.println("Enter a number from 1 to 5.");
									continue;
								}
								break;
							} catch (InputMismatchException e) {
								System.out.println("Enter number only.");
								scanner.nextLine();
							}
						}

						while (model.getCount() < numberOfGrade) {
							try {
								System.out.print("Enter grade: ");
								double enterGrade = scanner.nextDouble();
								scanner.nextLine();

								model.addGrade(enterGrade);

							} catch (InputMismatchException e) {
								System.out.println("Enter number only.");
								scanner.nextLine();
							} catch (IllegalArgumentException e) {
								System.out.println(e.getMessage());
							}

						}

						double average = ServiceGrade.calculateTotalAvg(model);
						System.out.println("Average Grade: " + average);
						letterGrade = ServiceGrade.calculateAvgGrade(average);
						System.out.println("Letter Grade: " + letterGrade);

						try {
							GradeFileService.saveResult(model, average, letterGrade);
							System.out.println("Result saved successfully.");
						} catch (IOException e) {
							System.out.println("Cannot save file: " + e.getMessage());
						}

						// အားလုံး အောင်မြင်စွာ ပြီးဆုံးမှသာ while(true) မှ ထွက်ရန်
						break;

					} catch (NumberFormatException e) {
						System.out.println("Invalid ID! Please enter numbers only.");
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
				}

			}

			else if (choice == 2) {

				try {

					List<GradeModel> records = ServiceGrade.getAllRecords();
					if (records.isEmpty()) {
						System.out.println("No student records found.");
					} else {
						records.forEach(System.out::println);
					}
				} catch (IOException e) {
					System.out.println("Error reading student records: " + e.getMessage());
				}

			} else if (choice == 3) {

				System.out.println("-----Search Student By ID-----");

				System.out.print("\nEnter ID you want to search: ");

				try {
					int searchId = Integer.parseInt(scanner.nextLine().trim());

					List<GradeModel> loadFileHistory = ServiceGrade.getAllRecords();

					ServiceGrade.findById(loadFileHistory, searchId).ifPresentOrElse(
							student -> System.out.println("Found Student: " + student),
							() -> System.out.println("ID: " + searchId + " not found."));
				} catch (IOException e) {
					System.out.println("Error reading student records: " + e.getMessage());
				} catch (NumberFormatException e) {

					System.out.println("Invalid ID! Please enter numbers only.");

				}

			} else if (choice == 4) {

				System.out.println("-----Search Student By Name-----");
				System.out.print("\nEnter Name keyword to search: ");
				String keyword = scanner.nextLine().trim();

				try {
					List<GradeModel> matchedStudents = ServiceGrade.searchByName(ServiceGrade.getAllRecords(), keyword);

					if (matchedStudents.isEmpty()) {

						System.out.println("No student found matching: " + keyword);

					} else {

						matchedStudents.forEach(s -> System.out.println("Matched :" + s));

					}

				} catch (IOException e) {
					System.out.println("Error reading student records: " + e.getMessage());
				}

			} else if (choice == 5) {

				// 3. ပျမ်းမျှအမှတ် အများဆုံး ကျောင်းသား ရှာထုတ်ခြင်း
				try {
					ServiceGrade.findTopScorer(ServiceGrade.getAllRecords())
							.ifPresent(top -> System.out.printf("\nTop Scorer: %s (ID: %d) | Average: %.2f%n",
									top.getStudentName(), top.getStudentId(), ServiceGrade.calculateTotalAvg(top)));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			} else {

				if (choice == 6) {

					System.out.println("Program closed.");

					scanner.close();

					return;

				}

			}

			System.out.print("Do you want to continue (y/n)? ");
			ans = scanner.nextLine().trim();

		} while (ans.contentEquals("y"));

	}
}