package com.jindal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.jindal.entity.student;
@Service
public class stservice {


student student ;
@Autowired
istudent istudent ;
//Get entity set method
	
public List<student> getdata() 
{
	
return istudent.findAll();
}


public student postdata( @RequestBody student student ) 
{
return istudent.save(student)	;

}

public String deletedata(long id) {
    if (istudent.existsById(id)) {
        istudent.deleteById(id);
        return "Student with id " + id + " deleted successfully";
    } else {
        return "Student with id " + id + " not found";
    }
}

public List<student> findphone(String prefix)
{
return istudent.findByPhoneStartingWith(prefix) ;
}


public student putdata( long id  ,  student student ) 
{

student  existing = istudent.getById(id) ;
if (student.getName() != null)
{
	existing.setName(student.getName());
}
if (student.getFather() != null)
{
existing.setFather(student.getFather());
}

if (student.getCity() != null)
{
existing.setCity(student.getCity());
}

if (student.getState() != null )
{
existing.setState(student.getState());
}


if (student.getPhone() != null)
{
 existing.setPhone(student.getPhone());
}
return istudent.save(existing) ;
}

}

