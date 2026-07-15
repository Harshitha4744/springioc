package Spring3;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Wynk implements Spotify {
	public void play()
	{
		System.out.println("Wynk music");
	}

}
