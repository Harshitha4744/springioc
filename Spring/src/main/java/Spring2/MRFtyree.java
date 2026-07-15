package Spring2;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class MRFtyree implements Tyre{
	
	public void play() {
		System.out.println("The MRF tyre is playing");
	}
	
}
