package com.rushi.demo;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="students")
public class Students {
	@Id
	@Column(name="rollnumber")
	@GeneratedValue(strategy= GenerationType.IDENTITY)
int rollno;
	@Column(name="studentName")
String name;
	@Column(name="schoolName")
String schoolName;
	@Column(name="address")
String address;

public Students() {
	// TODO Auto-generated constructor stub
}

public Students( String name, String schoolName, String address) {
	
	this.name = name;
	this.schoolName = schoolName;
	this.address = address;
}

public int getRollno() {
	return rollno;
}

public void setRollno(int rollno) {
	this.rollno = rollno;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getSchoolName() {
	return schoolName;
}

public void setSchoolName(String schoolName) {
	this.schoolName = schoolName;
}

public String getAddress() {
	return address;
}

public void setAddress(String address) {
	this.address = address;
}

}
