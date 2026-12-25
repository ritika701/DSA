import java.util.*;

//UNDERSTANDING COMPARATOR
public class UnderstandingComparator{
    static class Student implements Comparable<Student> {
        String name;
        int ht;
        int wt;
        int marks;
        
        Student(String name, int ht, int wt, int marks){
            this.name = name;
            this.ht = ht;
            this.wt = wt;
            this.marks = marks;
        }
        
        public String toString(){
            return this.name + "-> " + this.ht + "," + this.wt + ", " + this.marks;
        }
        
        public int compareTo(Student other){
            return this.ht - other.ht;
        }
    }
    
    static class StudentWeightComparator implements Comparator<Student> { //why not use this ? It's not Student class (this is StudentHeightComparator)
        public int compare(Student s1, Student s2){
            return s1.wt - s2.wt;
        }
    }

    static class StudentMarksComparator implements Comparator<Student> { //if ht,wt,marks are private we can make this class inside Student class. If we make it inside student class then we need to create pq like this --> PriorityQueue<Student> pqMarks = new PriorityQueue<>(new Student.StudentMarksComparator());
        public int compare(Student s1, Student s2){
            return s1.marks - s2.marks;
        }
    }
  
    public static void main(String[] args) throws Exception {
        Student[] students = new Student[5];
        students[0] = new Student("Amit", 180, 75, 90);
        students[1] = new Student("Sumit", 150, 85, 33);
        students[2] = new Student("Neha", 185, 72, 99);
        students[3] = new Student("Kunal", 165, 65, 75);
        students[4] = new Student("Aryan", 177, 55, 88);
        
        PriorityQueue<Student> pq = new PriorityQueue<>(); //use student comparable as nothing is passed
        PriorityQueue<Student> pqWt = new PriorityQueue<>(new StudentWeightComparator());  //If we provide comparator it will not use comparable
        PriorityQueue<Student> pqMarks = new PriorityQueue<>(new StudentMarksComparator());
        for(Student student: students){
            pq.add(student);
            pqWt.add(student);
            pqMarks.add(student);
        }
        
        System.out.println("On the basis of height");
        while(pq.size() > 0){
            Student student = pq.peek();
            pq.remove();
            System.out.println(student);
        }
        
        System.out.println("On the basis of weight");
        while(pqWt.size() > 0){
            Student student = pqWt.peek();
            pqWt.remove();
            System.out.println(student);
        }
        
        System.out.println("On the basis of marks");
        while(pqMarks.size() > 0){
            Student student = pqMarks.peek();
            pqMarks.remove();
            System.out.println(student);
        }
    }
}