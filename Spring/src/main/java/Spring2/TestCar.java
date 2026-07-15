package Spring2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestCar {
	
	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(Myconfig.class);
		Car c1 = ac.getBean(Car.class);
		c1.use();
	}
	
	 

}
