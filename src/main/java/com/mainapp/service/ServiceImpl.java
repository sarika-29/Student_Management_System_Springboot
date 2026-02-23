package com.mainapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mainapp.entity.Student;
import com.mainapp.repo.StudentRepository;

@Service
public class ServiceImpl implements StudentService{

@Autowired
StudentRepository studentrepository;

@Override
 public List<Student> getAllStudents(){
	 
	List<Student> list = studentrepository.findAll();
	
	return list;
 }

@Override
 public Student saveStudent(Student student) {
	 return studentrepository.save(student);
 }

@Override
public Student getById(int id) {
	// TODO Auto-generated method stub
	return studentrepository.findById(id).get();

}

@Override
public void deleteById(int id) {
	// TODO Auto-generated method stub
	 studentrepository.deleteById(id);
}
}
