package BusinessLogic;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import EntityOrDTO.GradeModel;
import RepositoryOrDataAccess.GradeFileService;

public class ServiceGrade {

	public static char calculateAvgGrade(double grade) {
		if (grade >= 90 && grade <= 100)
			return 'A';
		else if (grade >= 80)
			return 'B';
		else if (grade >= 70)
			return 'C';
		else
			return 'D';
	}

	// Java Stream (mapToDouble + average) ဖြင့် ပျမ်းမျှအမှတ် တွက်ချက်ခြင်း
	public static double calculateTotalAvg(GradeModel model) {
		return model.getGrades().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
	}

	// 1. ID ဖြင့် ကျောင်းသားရှာခြင်း (filter + findFirst)
	public static Optional<GradeModel> findById(List<GradeModel> records, int targetId) {
		return records.stream().filter(student -> student.getStudentId() == targetId).findFirst();
	}

	// 2. နာမည်ဖြင့် ကျောင်းသားရှာခြင်း (filter + toList)
	public static List<GradeModel> searchByName(List<GradeModel> records, String keyword) {
		return records.stream()
				.filter(student -> student.getStudentName().toLowerCase().contains(keyword.toLowerCase())).toList();
	}

	// 3. ပျမ်းမျှအမှတ် အများဆုံး ကျောင်းသားရှာခြင်း (max + Comparator)
	public static Optional<GradeModel> findTopScorer(List<GradeModel> records) {
		return records.stream().max(Comparator.comparingDouble(ServiceGrade::calculateTotalAvg));
	}

	public static List<GradeModel> getAllRecords() throws IOException {
		return GradeFileService.loadHistory();
	}
}