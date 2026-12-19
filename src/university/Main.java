package university;

import java.time.LocalDate;
import java.util.*;

public class Main {
    private static Scanner in = new Scanner(System.in);
    private static Scanner preIn;
    private static final University uni = new University("ВГУ");
    private static final Map<Integer, Employee> employees = new LinkedHashMap<>();
    private static final Map<String, Project> projects = new LinkedHashMap<>();
    private static final Map<Integer, Course> courses = new LinkedHashMap<>();

    public static void main(String[] args) {
        run();
    }

    public static boolean setIn(Scanner newIn){
        if (preIn != null) {
            return false;
        }else {
            preIn = in;
            in = newIn;
            return true;
        }
    }

    public static void reSetIn(){
        in = preIn;
        preIn = null;
    }

    private static void run(){
        while (true) {
            System.out.println("\n=== Университетская информационная система ===");
            System.out.println("1 Добавить факультет      2 Добавить кафедру");
            System.out.println("3 Добавить сотрудника     4 Назначить декана");
            System.out.println("5 Прикрепить к кафедре    6 Создать проект и включить в него");
            System.out.println("7 Создать курс и назначить преподавателя");
            System.out.println("8 Показать структуру      0 Выход");
            System.out.println("9 Загрузить команды из файла");
            System.out.print("> ");
            if (!in.hasNextLine()) return;
            try {
                String cmd = in.nextLine().trim();
                if (preIn != null) System.out.println(cmd);
                switch (cmd) {
                    case "1" -> addFaculty();
                    case "2" -> addInstitute();
                    case "3" -> addEmployee();
                    case "4" -> assignDean();
                    case "5" -> attach();
                    case "6" -> joinProject();
                    case "7" -> assignCourse();
                    case "8" -> uni.printStructure();
                    case "9" -> loadFromFile();
                    case "0" -> { return; }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void run(Scanner newIn) {
        if (!setIn(newIn)){
            System.out.println("слот вывода занят");
            return;
        }
        try {
            run();
        } finally {
            reSetIn();
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt + ": ");
        String s = in.nextLine().trim();
        if (preIn != null) System.out.println(s);
        return s;
    }

    private static Faculty findFaculty(String name) {
        for (Faculty f : uni.getFaculties()) if (f.getName().equals(name)) return f;
        throw new IllegalArgumentException("нет факультета " + name);
    }

    private static Institute findInstitute(String name) {
        for (Faculty f : uni.getFaculties())
            for (Institute i : f.getInstitutes()) if (i.getName().equals(name)) return i;
        throw new IllegalArgumentException("нет кафедры " + name);
    }

    private static Employee findEmployee(int ssNo) {
        Employee e = employees.get(ssNo);
        if (e == null) throw new IllegalArgumentException("нет сотрудника " + ssNo);
        return e;
    }

    private static void addFaculty() { uni.addFaculty(ask("Название факультета")); }

    private static void addInstitute() {
        Faculty f = findFaculty(ask("Факультет"));
        f.addInstitute(ask("Название кафедры"), ask("Адрес"));
    }

    private static void addEmployee() {
        String type = ask("Тип (a - административный, r - научный, l - преподаватель)");
        int ssNo = Integer.parseInt(ask("Социальный код"));
        String name = ask("Имя");
        String email = ask("E-mail");
        Employee e;
        switch (type) {
            case "a" -> e = new AdministrativeEmployee(ssNo, name, email);
            case "r" -> e = new ResearchAssociate(ssNo, name, email, ask("Область исследований"));
            case "l" -> e = new Lecturer(ssNo, name, email, ask("Область исследований"));
            default -> throw new IllegalArgumentException("неизвестный тип");
        }
        employees.put(ssNo, e);
    }

    private static void assignDean() {
        Faculty f = findFaculty(ask("Факультет"));
        f.setDean(findEmployee(Integer.parseInt(ask("Социальный код декана"))));
    }

    private static void attach() {
        Employee e = findEmployee(Integer.parseInt(ask("Социальный код")));
        if (!(e instanceof ResearchAssociate r)) throw new IllegalArgumentException("не научный сотрудник");
        r.attachTo(findInstitute(ask("Кафедра")));
    }

    private static void joinProject() {
        Employee e = findEmployee(Integer.parseInt(ask("Социальный код")));
        if (!(e instanceof ResearchAssociate r)) throw new IllegalArgumentException("не научный сотрудник");
        String pn = ask("Название проекта");
        Project p = projects.get(pn);
        if (p == null) {
            p = new Project(pn, LocalDate.parse(ask("Начало (гггг-мм-дд)")), LocalDate.parse(ask("Окончание (гггг-мм-дд)")));
            projects.put(pn, p);
        }
        r.joinProject(p, Integer.parseInt(ask("Часов")));
        System.out.println("Статус проекта: " + p.getStatus(LocalDate.now()));
    }

    private static void assignCourse() {
        Employee e = findEmployee(Integer.parseInt(ask("Социальный код")));
        if (!(e instanceof Lecturer l)) throw new IllegalArgumentException("не преподаватель");
        int id = Integer.parseInt(ask("ID курса"));
        Course c = courses.get(id);
        if (c == null) {
            c = new Course(id, ask("Название курса"), Float.parseFloat(ask("Часов в неделю")));
            courses.put(id, c);
        }
        l.teach(c);
    }

    private static void loadFromFile() {
        String path = ask("Путь к файлу").replace("\"", "");
        try (Scanner file = new Scanner(new java.io.File(path), "UTF-8")) {
            run(file);
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден: " + path);
        }
    }
}
