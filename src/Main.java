import java.time.LocalDate;
import java.util.Arrays;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        University university = new University("Vip University", "USA", LocalDate.of(2000,5,24),2000);

        College college = new College("Vip College", "Germany", LocalDate.of(2000,5,24),2000);

        School school = new School("Vip School", "Japan", LocalDate.of(2000,5,24),2000);

        Student[] students = new Student[10];
        students[0] = new Student("Albina","Mustafaeva","Woman",LocalDate.of(2024,9,1),university);
        students[1] = new Student("Asema","Sultanmuratova","Woman",LocalDate.of(2024,9,1),university);
        students[2] = new Student("Amir","Habibov","Man",LocalDate.of(2023,9,1),college);
        students[3] = new Student("Tom","Kaulitz","Man",LocalDate.of(2014,9,1),school);
        students[4] = new Student("Bill","Kaulitz","Man",LocalDate.of(2014,9,1),school);
        students[5] = new Student("Sasha","Andrev","Man",LocalDate.of(2011,9,1),college);
        students[6] = new Student("Aleksandra","Trusova","Woman",LocalDate.of(2010,9,1),university);
        students[7] = new Student("Djony","Depp","Man",LocalDate.of(2020,9,1),university);
        students[8] = new Student("Galina","Aleksandrovna","Woman",LocalDate.of(1987,9,1),school);
        students[9] = new Student("Anna","Kanstantinovna","Woman",LocalDate.of(1987,9,1),school);

        for(int i = 0; i <= students.length; i++){
            students[i].getStudentsEducationCenter();
            students[i].getStudentsEducationYear();
            System.out.println("-------------------------------------");
        }
    }


}