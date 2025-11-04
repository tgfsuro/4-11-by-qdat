import java.util.*;

/* Lớp cơ sở cho Student/Teacher/Advisor */
abstract class Person {
    private final String fullName, email;
    protected Person(String fullName, String email) { this.fullName = fullName; this.email = email; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String toString() { return fullName + " <" + email + ">"; }
}

/* Sinh viên: có fullname, id, email */
class Student extends Person {
    private final String id;
    public Student(String id, String fullName, String email) { super(fullName, email); this.id = id; }
    public String getId() { return id; }
    public String toString() { return "Student[id=" + id + ", " + super.toString() + "]"; }
}

/* Giảng viên: có fullname, id, email, title */
class Teacher extends Person {
    private final String id, title;
    public Teacher(String id, String fullName, String email, String title) { super(fullName, email); this.id = id; this.title = title; }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String toString() { return "Teacher[id=" + id + ", title=" + title + ", " + super.toString() + "]"; }
}

/* Người hướng dẫn ngoài trường: không có ID */
class Advisor extends Person {
    public Advisor(String fullName, String email) { super(fullName, email); }
    public String toString() { return "Advisor[" + super.toString() + "]"; }
}

/* KLTN<T, V>: 1 sinh viên + 1 người hướng dẫn + tên khoá luận; so sánh theo chữ cái đầu của tên */
class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<?,?>> {
    private final T student;
    private final V mentor;     // Teacher hoặc Advisor
    private final String title; // tên khoá luận

    public KLTN(T student, V mentor, String title) {
        if (!(mentor instanceof Teacher) && !(mentor instanceof Advisor))
            throw new IllegalArgumentException("Mentor must be Teacher or Advisor");
        this.student = student;
        this.mentor = mentor;
        this.title = title.trim();
        if (this.title.isEmpty()) throw new IllegalArgumentException("Empty title");
    }

    /* Lấy chữ cái đầu tiên (bỏ ký tự không phải chữ) để sắp xếp */
    private char firstLetter() {
        for (int i = 0; i < title.length(); i++) {
            char c = title.charAt(i);
            if (Character.isLetter(c)) return Character.toUpperCase(c);
        }
        return Character.toUpperCase(title.charAt(0));
    }

    public int compareTo(KLTN<?,?> o) {
        int a = Character.compare(this.firstLetter(), o.firstLetter());
        return a != 0 ? a : this.title.compareToIgnoreCase(o.title);
    }

    public String toString() {
        String role = (mentor instanceof Teacher) ? "Mentor(Teacher)" : "Mentor(Advisor)";
        return "KLTN{title=\"" + title + "\", student=" + student + ", " + role + "=" + mentor + "}";
    }
}

/* Danh sách có thể sắp xếp; print() in theo thứ tự sau sort */
class ListSortable<E extends Comparable<? super E>> {
    private final List<E> list = new ArrayList<>();
    public void add(E e) { list.add(e); }
    public void addAll(Collection<E> c) { list.addAll(c); }
    public void print() { List<E> cp = new ArrayList<>(list); Collections.sort(cp); for (E e : cp) System.out.println(e); }
}

/* Demo tối thiểu theo đề: tạo danh sách KLTN và gọi print() */
public class ThesisApp {
    public static void main(String[] args) {
        Student s1 = new Student("SV001", "Nguyen Van An", "an.nguyen@uni.edu");
        Student s2 = new Student("SV002", "Le Thi Binh", "binh.le@uni.edu");
        Student s3 = new Student("SV003", "Tran Quang Dat", "dat.tran@uni.edu");
        Student s4 = new Student("SV004", "Pham Gia Hang", "hang.pham@uni.edu");

        Teacher t1 = new Teacher("GV101", "Assoc. Prof. Pham Minh", "minh@uni.edu", "PGS.TS");
        Teacher t2 = new Teacher("GV102", "Dr. Doan Thu", "thu@uni.edu", "TS");

        Advisor a1 = new Advisor("Hoang Vu", "vu@company.com");
        Advisor a2 = new Advisor("Ngoc Anh", "anh@lab.org");

        KLTN<Student, Person> k1 = new KLTN<>(s1, t1, "AI cho nhận dạng tiếng nói");
        KLTN<Student, Person> k2 = new KLTN<>(s2, a1, "Blockchain trong chuỗi cung ứng");
        KLTN<Student, Person> k3 = new KLTN<>(s3, t2, "Xử lý ngôn ngữ tự nhiên cho tiếng Việt");
        KLTN<Student, Person> k4 = new KLTN<>(s4, a2, "3D Reconstruction using Multi-View Stereo");

        ListSortable<KLTN<Student, Person>> lst = new ListSortable<>();
        lst.addAll(Arrays.asList(k1, k2, k3, k4));
        lst.print();
    }
}
