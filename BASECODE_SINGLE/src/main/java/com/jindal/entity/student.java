package com.jindal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.* ;

@Entity
@Table(name = "mmstudent" )
public class student {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id" , nullable = false , unique = true )
private Long id ;
@Column(name = "name" ) 
private String name ;
@Column(name = "father" )
private String father ;
@Column(name = "city" )
private String city ;
@Column(name = "state" )
private String state ;
@Column(name = "phone" )
private String phone ;
//@ManyToOne(cascade = CascadeType.ALL , fetch = FetchType.LAZY)
//@JoinColumn(name = "department" ,referencedColumnName = "depid" , nullable = false)
//private department department ;
//public department getDepartment() {
//	return department;
//}
//public void setDepartment(department department) {
//	this.department = department;
//}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getFather() {
	return father;
}
public void setFather(String father) {
	this.father = father;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}	


}

