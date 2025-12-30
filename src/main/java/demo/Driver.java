package demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext ac=new ClassPathXmlApplicationContext("myconfig.xml");
		Student s=(Student)ac.getBean("studentBean");
		System.out.println(s.getName());
		System.out.println("--------------------------");
		System.out.println(s.getSubject());
		System.out.println("--------------------------");
		System.out.println(s.getMarks());
	}
}
