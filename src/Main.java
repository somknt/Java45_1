class Animal { 
 protected String name; 
protected int age; 
 
 public Animal(String name, int age) { 
 this.name = name; 
 this.age = age; 
 } 
 
 public void eat() { 
 System.out.println(name + "は食べている。"); 
 } 
 
 public void sleep() { 
 System.out.println(name + "は眠っている。"); 
 } 
} 
 
// Person クラス 
class Person extends Animal { 
 public Person(String name, int age) { 
 super(name, age); 
 } 
 
 protected String show() { 
 return String.format("%s（%d 歳）です。", this.name, this.age); 
 } 
} 
 
// StudentPerson クラス 
class StudentPerson extends Person { 
 public StudentPerson(String name, int age) { 
 super(name, age); 
 }
 public String study() { 
	 return String.format("%d 歳 の %s は 、 勉強しています 。 ", this.age, 
	this.name); 
	 } 
	} 
	 
	// Main クラス 
	public class Main { 
	 public static void main(String[] args) { 
	 Animal lion = new Animal("ライオン", 5); 
	 lion.eat(); 
	 lion.sleep(); 
	 
	 Person p = new Person("山田太郎", 30); 
	 System.out.println(p.show()); 
	 p.eat(); 
	 p.sleep(); 
	 
	 StudentPerson s = new StudentPerson("田中花子", 19); 
	 System.out.println(s.show()); 
	 s.eat(); 
	 s.sleep(); 
	 System.out.println(s.study()); 
	 } 
	} 
