package com.monali;

public class Student1 {

	
	Student1(){
		System.out.println("Hello I'm Student1");
	}
	Student1(String name){
		System.out.println("Hello :"+name);
	}
	Student1(int age){
		System.out.println("Age"+age);
	}
	public static void main(String[]args) {
	Student1 obj1 = new Student1();
	Student1 obj2 = new Student1("Rahul");
	Student1 obj3 = new Student1(22);
  
   }
}
