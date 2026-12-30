package oops2;


class Student3{
	int rollNo;
	String name;
	static String college="Kite";
	Student3(int rollNo,String name) {
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(college);
	}
}
public class student {

	public static void main(String[] args) {
		Student3 s1=new Student3(10,"mugil");
		Student3 s1=new Student3(11,"rajiv");// TODO Auto-generated method stub

	}

}
