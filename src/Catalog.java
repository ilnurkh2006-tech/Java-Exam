import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Course> courses = new LinkedHashMap<>();

    public void add(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Курс не может быть null");
        }
        if (courses.containsKey(course.getCode())) {
            throw new IllegalArgumentException("Курс с кодом " + course.getCode() + " уже существует");
        }
        courses.put(course.getCode(), course);
    }

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courses.get(code));
    }

    public boolean remove(String code) {
        return courses.remove(code) != null;
    }

    public List<Course> getAll() {
        return new ArrayList<>(courses.values());
    }

    public List<String> titlesByTeacher(String teacher) {
        return courses.values().stream()
                .filter(course -> course.getTeacher().equals(teacher))
                .sorted((left, right) -> Integer.compare(right.getStudents(), left.getStudents()))
                .map(Course::getTitle)
                .collect(Collectors.toList());
    }

    public Map<Integer, List<Course>> groupByCredits() {
        return courses.values().stream()
                .collect(Collectors.groupingBy(
                        Course::getCredits,
                        LinkedHashMap::new,
                        Collectors.toList()));
    }
}
