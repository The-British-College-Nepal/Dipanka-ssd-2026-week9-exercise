package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 *
 * Task 1 (Issue #1): Complete Question 1 methods (filter, map, sorted, average).
 * Task 2 (Issue #2): Complete Question 2 methods (IntStream cubes, random unique stream).
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class StreamAnalytics {

    public List<Student> getHighScoringStudents(List<Student> students) {
        // TODO (Issue #1): Use students.stream().filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)...
        return Collections.emptyList();
    }

    public List<String> getUpperCaseSortedNames(List<Student> students) {
        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        // TODO (Issue #2): Use IntStream.rangeClosed(startInclusive, endInclusive).map(n -> n * n * n).boxed()...
        return Collections.emptyList();
    }

    public List<Integer> generateUniqueRandoms(int count) {
        // TODO (Issue #2): Use Stream.generate(Math::random).map(n -> (int)(n * 5 + 1)).limit(count).distinct()...
        return Collections.emptyList();
    }
}
