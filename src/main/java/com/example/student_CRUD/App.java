package com.example.student_CRUD;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
	public static void main(String[] args) {
		StudentDAO dao = new StudentDAO();

//		// INSERT
//        Student s1 = new Student();
////        s1.setId(1);
//        s1.setName("RAJA");
//        s1.setDept("CSE");
//        s1.setMarks(90);
//        dao.saveStudent(s1);
//
//        Student s2 = new Student();
////        s2.setId(2);
//        s2.setName("Ramesh");
//        s2.setDept("ECE");
//        s2.setMarks(70);
//        dao.saveStudent(s2);
//        
//        Student s3 = new Student();
////      s3.setId(2);
//      s3.setName("Kannan");
//      s3.setDept("ECE");
//      s3.setMarks(80);
//      dao.saveStudent(s3);
		//update
		Student s2=new Student();
		s2.setId(2);
		s2.setName("ILYAS");
		dao.updateStudent(s2);
        // DELETE
//        dao.deleteStudent(2);

        // READ (LIST)
        List<Student> list = (List<Student>) dao.getAllStudents();
        for (Student s : list) {
            System.out.println(s.getId() + " " + s.getName());
        }

        System.out.println("Operation completed");
    }
	}

    
