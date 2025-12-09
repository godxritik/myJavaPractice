package CollectionsFramework.ComparatorExamples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class MyComparator2 implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2){
            return s1.getName().compareTo(s2.getName());
    }
}

public class SortingStudentsUsingComparator {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ritik", 23));
        students.add(new Student("Rahul", 26));
        students.add(new Student("Pradumn", 25));
        students.add(new Student("Aman", 22));
        students.add(new Student("Yasmin", 34));
        students.add(new Student("Akhil", 27));

        students.sort(new MyComparator2());

        for (Student s : students){
            System.out.println(s.getName() + " : " + s.getAge());
        }

    }

}
