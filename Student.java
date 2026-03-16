package dsaproject;

public class Student {
	int id;
	String name;
	int year;
	
	public Student (int id, String name, int year) {
		this.id=id;
		this.name=name;
		this.year=year;
	}
	public void display() {
		System.out.println("Student ID:" + id+"Name:"+name+"Year:"+year);
	}
	
}