import java.util.*;

//UNDERSTANDING COMPARABLE
public class UnderstandingComparable{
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
  
  
    public static void main(String[] args) throws Exception {

        // Student s = new Student("A", 179, 80, 100);
        // System.out.println(s);

        Student[] students = new Student[5];
        students[0] = new Student("Amit", 180, 75, 90);
        students[1] = new Student("Sumit", 150, 85, 33);
        students[2] = new Student("Neha", 185, 72, 99);
        students[3] = new Student("Kunal", 165, 65, 75);
        students[4] = new Student("Aryan", 177, 55, 88);
        
        PriorityQueue<Student> pq = new PriorityQueue<>();
        for(Student student: students){
            pq.add(student);
        }
        
        while(pq.size() > 0){
            Student student = pq.peek();
            pq.remove();
            System.out.println(student);
        }
    }
}