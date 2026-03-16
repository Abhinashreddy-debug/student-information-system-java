package sis;

import java.util.*;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();
    HashMap<Integer, Student> studentMap = new HashMap<>();
    // add student
    public void addStudent(Student s){
        students.add(s);
        studentMap.put(s.id, s);
        System.out.println("Student added successfully");
    }

    // view students
    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for(Student s : students){
            s.display();
        }
    }

    // search student
    public void searchStudent(int id){
        if(studentMap.containsKey(id)){
            studentMap.get(id).display();
        }
        else{
            System.out.println("Student not found");
        }
    }

    // delete student
    public void deleteStudent(int id){
        if(studentMap.containsKey(id)){
            Student s = studentMap.get(id);
            students.remove(s);
            studentMap.remove(id);
            System.out.println("Student deleted successfully");
        }
        else{
            System.out.println("Student not found");
        }
    }
}