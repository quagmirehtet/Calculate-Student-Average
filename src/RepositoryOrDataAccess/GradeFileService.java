package RepositoryOrDataAccess;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Stream;

import EntityOrDTO.GradeModel;

public class GradeFileService {

	private static final Path HISTORY_FILE = Path.of("grade_history.txt");

	private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private GradeFileService() {

	}

	public static void saveResult(GradeModel model, double average, char letterGrade) throws IOException {

		String line = String.format(Locale.ROOT,
				"%s | ID: %d | Name: %s | Grades: %s | Average: %.2f | Letter Grade: %c%n",
				LocalDateTime.now().format(TIMESTAMP), model.getStudentId(), model.getStudentName(), model.getGrades(),
				average, letterGrade);

		Files.writeString(HISTORY_FILE, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);

	}

	public static void showHistory() throws IOException {

		System.out.println(Files.readString(HISTORY_FILE));

	}

	public static List<GradeModel> loadHistory() throws IOException {

		if (!Files.exists(HISTORY_FILE)) {

			return Collections.emptyList();

		}

		try (Stream<String> lines = Files.lines(HISTORY_FILE)) {

			return lines.filter(line -> line.contains("| ID:") && line.contains("| Name:"))
					.map(GradeFileService::parseLineToModel).filter(Objects::nonNull).toList();

		}
	}

	private static GradeModel parseLineToModel(String line) {

		try {
			String[] parts = line.split("\\|");

			int id = Integer.parseInt(parts[1].replace("ID:", "").trim());
			String name = parts[2].replace("Name:", "").trim();

			GradeModel model = new GradeModel(id, name);

			String gradesRaw = parts[3].replace("Grades:", "").replace("[", "").replace("]", "").trim();
			
			if (!gradesRaw.isEmpty()) {
                for (String g : gradesRaw.split(",")) {
                    model.addGrade(Double.parseDouble(g.trim()));
                }
            }
			
			return model;

		} catch (Exception e) {

			System.out.println("Skipping invalid line: " + line);

			return null;

		}

	}

}
