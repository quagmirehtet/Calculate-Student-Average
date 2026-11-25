package FileHandlingForStudentGrade;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import StudentAverageConsole.GradeModel;

public class GradeFileService {

	private static final Path HISTORY_FILE = Path.of("grade_history.txt");

	private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private GradeFileService() {

	}

	public static void saveResult(GradeModel model, double average, char letterGrade) throws IOException {

		String line = String.format(Locale.ROOT, "%s | Grades: %s | Average: %.2f | Letter Grade: %c%n",
				LocalDateTime.now().format(TIMESTAMP), model.getGrades(), average, letterGrade);

		Files.writeString(HISTORY_FILE, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);

	}

	public static void showHistory() throws IOException {

		if (Files.notExists(HISTORY_FILE)) {
			System.out.println("No saved history yet.");
			return;
		}

		System.out.println(Files.readString(HISTORY_FILE));

	}

}
