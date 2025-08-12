class Animal {
	String name = "Generic Animal";

	void sound() {
      	System.out.println("Animal makes a sound");
}
}
class Dog extends Animal {
	String name = "Dog";

	@Override
	void sound() 
	{
		super.sound();
		System.out.println("Dog barks");
}

void showNames() 
{
	System.out.println("Child class name: " + name);
	System.out.println("Parent class name: " + super.name);
}
}
public class lab3_que2{
	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.sound();
		dog.showNames();
		System.out.println("Upcasting:");  //que 3
		Animal obj = new Dog();
		obj.sound();
		System.out.println("Accessing name: "+obj.name);

}
}
