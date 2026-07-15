package Springioc_d;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Testmobile {
	public static void main(String[] args) {
		
	

     ApplicationContext ac=new AnnotationConfigApplicationContext(Myconfig.class);
     Mobile m=ac.getBean(Mobile.class);
     m.use();
				
				
	}

}

