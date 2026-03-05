package com.jindal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity	
@Table(name = "department")
public class department {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "depid" , nullable = false , unique = true)
private Long id ;
@Column(name = "department")
private String department ;
public Long getDepid() {
	return id;
}
public void setDepid(Long id) {
	this.id = id;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public department(Long id, String department) {
	super();
	this.id = id;
	this.department = department;
}

}
