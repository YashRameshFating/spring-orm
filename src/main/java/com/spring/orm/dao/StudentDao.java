package com.spring.orm.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.spring.orm.entities.Student;

public class StudentDao {
	private HibernateTemplate hibernateTemplate;
   
	@Transactional
	public int insert(Student student) {
    	Integer i=(Integer) this.hibernateTemplate.save(student);
    	return i;
    }
	/**
	 * @return the hibernateTemplate
	 */
	//get single obj
	public Student getStudent(int studentId) {
		Student student=this.hibernateTemplate.get(Student.class, studentId);
	    return student;
	}
	//get all obj
	public List<Student> getAllStudents(){
	return 	this.hibernateTemplate.loadAll(Student.class);
		
	}
	//delete the data
	
	public void delete(int studentId) {
		Student student=this.hibernateTemplate.get(Student.class,studentId);
		this.hibernateTemplate.delete(student);
	}
	//updating data
	public void updateStudent(Student student) {
		
		this.hibernateTemplate.update(student);
	
	}
	
	
	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}
	/**
	 * @param hibernateTemplate the hibernateTemplate to set
	 */
	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
}
