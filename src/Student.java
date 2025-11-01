import java.time.LocalDate;

public class Student implements Study{
    private String name;
    private String surname;
    private String gender;
    private LocalDate dateOfStart;
    EducationCenter educationCenter;


    public Student(String name, String surname, String gender, LocalDate dateOfStart, EducationCenter educationCenter) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.dateOfStart = dateOfStart;
        this.educationCenter = educationCenter;
    }

    public Student(Student[] students) {
    }

    @Override
    public String toString() {
        return "\n==== Student info ====" +
                "\nName: " + name +
                "\nSurname: " + surname +
                "\nGender: " + gender +
                "\nDate of start: " + dateOfStart +
                "\nEducation center: " + educationCenter;
    }

    @Override
    public void getStudentsEducationCenter() {
        System.out.println(name + " " + surname + " Study in " + educationCenter + " Country: " + educationCenter.getLocatedCountry());

    }

    @Override
    public void getStudentsEducationYear() {
        System.out.println(name + " He/She  started studying in: " + dateOfStart.getYear() + " year");

    }
}
