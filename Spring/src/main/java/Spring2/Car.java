package Spring2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	@Autowired
	Tyre t1;
	
	void use() {
		t1.play();
	}
}
