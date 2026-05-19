package com.school.dao;

public class SchoolDAO {
int id;
String name;
float fees;
void main(String[] args) {
	SchoolDAO s=new SchoolDAO();
	s.id=1;
	s.name="ABC";
	s.fees=10000.00f;
	System.out.println(s.id);
	System.out.println(s.name);
	System.out.println(s.fees);
}}
