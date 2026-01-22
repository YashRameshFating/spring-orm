package com.spring.orm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {  
       ApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao=  context.getBean("studentDao",StudentDao.class);
        Student student=new Student(12458,"swami","sambhaji nagar");
//        int r=studentDao.insert(student);
//        System.out.println("done"+ r);
            
        BufferedReader br =new  BufferedReader(new InputStreamReader(System.in));
        boolean go=true;
        while(go) {
        	System.out.println("Press 1 for add new student");
        	System.out.println("Press 2 for display all student");
        	System.out.println("Press 3 for get details of single student");
        	System.out.println("Press 4 for delete student");
        	System.out.println("Press 5 for update  student");
        	System.out.println("Press 6 for exit");
           try {
        	   int input =Integer.parseInt(br.readLine());
        	   switch(input) {
        	   case 1:
        		   System.out.print("Enter id: ");
        		    int id = Integer.parseInt(br.readLine());

        		    System.out.print("Enter name: ");
        		    String name = br.readLine();

        		    System.out.print("Enter city: ");
        		    String city = br.readLine();

        		    Student s = new Student(id, name, city);
        		    studentDao.insert(s);

        		    System.out.println("Student added successfully");
        		    break;
      
        	   case 2:
        		   studentDao.getAllStudents()
                         .forEach(System.out::println);
       		        break;
        	   case 3:
        		    System.out.print("Enter id: ");
        		    int sid = Integer.parseInt(br.readLine());
        		    Student st = studentDao.getStudent(sid);
        		    System.out.println(st);

       		         break;
        	   case 4:
        	   
        		   break;
        	   case 5:
        		   System.out.print("Enter id: ");
        		    int uid = Integer.parseInt(br.readLine());

        		    System.out.print("Enter new name: ");
        		    String uname = br.readLine();

        		    System.out.print("Enter new city: ");
        		    String ucity = br.readLine();

        		    Student us = new Student(uid, uname, ucity);
        		    studentDao.updateStudent(us);
        		    System.out.println("Updated successfully");
        		    break;
       		        
        	   case 6:
        		   go=false;
       		         break;
        	   }
           }catch(Exception e) {
        	   System.out.println("invalid input...!");
           }
           
        }
       System.out.println("thanku for using my application");  
    }
}
