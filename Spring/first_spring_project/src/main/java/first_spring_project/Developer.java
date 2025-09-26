package first_spring_project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer {

	@Autowired
	Laptop l;
	
	public Developer() {
		System.out.println("Developer Class No-args Constructor");
	}
}
