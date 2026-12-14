import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        Course[] courses = {
                new Course("Java", "Java Basics", "Иванова А.А.", 4, 28),
                new Course("DB", "Databases", "Петров П.П.", 6, 35),
                new Course("Python", "Python Basics", "Иванова А.А.", 5, 31),
                new Course("C++", "C++ Basics", "Сидоров С.С.", 6, 24),
                new Course("Ruby", "Ruby Basics", "Петров П.П.", 5, 40),
                new Course("Rust", "Rust Basics", "Иванова А.А.", 3, 19)
        };

        for (Course course : courses) {
            catalog.add(course);
        }

        System.out.println("Все курсы:");
        catalog.getAll().forEach(System.out::println);

        System.out.println("\nПоиск Java:");
        System.out.println(catalog.findByCode("Java"));

        System.out.println("\nКурсы Иванова А.А. по числу студентов:");
        System.out.println(catalog.titlesByTeacher("Иванова А.А."));

        System.out.println("\nГруппировка по кредитам:");
        System.out.println(catalog.groupByCredits());

        System.out.println("\nУдаление DB:");
        System.out.println(catalog.remove("DB"));

        System.out.println("\nПовторное удаление DB:");
        System.out.println(catalog.remove("DB"));

        try {
            new Course("", "Без кода", "Преподаватель", 3, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка некорректных данных: " + e.getMessage());
        }

        try {
            catalog.add(new Course("Java", "Дубликат", "Другой преподаватель", 4, 12));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления дубликата: " + e.getMessage());
        }

        List<Course> copy = catalog.getAll();
        copy.clear();
        System.out.println("\nХранилище после очистки копии: " + catalog.getAll().size() + " курсов");
    }
}
