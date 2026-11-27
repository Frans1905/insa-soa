package fr.insa.soa.RestProject;

import java.util.ArrayList;
import java.util.List;

public class Student {
	private String name;
	private String surname;
	private int id;
	private List<Request> requests;
	
	
	public Student() {
		this.requests = new ArrayList<Request>();
	}
	
	public Student(String name, String surname, int id) {
		super();
		this.name = name;
		this.surname = surname;
		this.id = id;
		this.requests = new ArrayList<Request>();
	}
	
	public Student(String name, String surname) {
		super();
		this.name = name;
		this.surname = surname;
		this.id = (Integer) null;
		this.requests = new ArrayList<Request>();
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public List<Request> getRequests() {
		return requests;
	}
	public void setRequests(List<Request> requests) {
		this.requests = requests;
	}
	
	public void addRequest(Request request) {
		this.requests.add(request);
	}
	
}
