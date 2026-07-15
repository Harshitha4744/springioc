package Springioc_d;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
	@Autowired
	Wynk W1;
	void use()
	{
		W1.play();
	}

}
