package inherantance;

class Animal{
	void eat() {
		System.out.println("Animal is Eating");
	}
	//varibel (probperties)
	//method
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is barking");
	}
}
public class singleinhertance {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.bark();

	}

}
