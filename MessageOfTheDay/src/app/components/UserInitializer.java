package app.components;

import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import app.entities.User;
import app.repositories.UserRepository;


@Component
public class UserInitializer 
{
	@Autowired
	private UserRepository userRepo;
	
	@PostConstruct
	public void init()
	{
		if (userRepo.count()==0)
		{
			User user = makeUser("Eren", "09083079888");
			userRepo.save(user);
			
			user = makeUser("Lib", "09083079888");
			userRepo.save(user);

		}
	}

	public User makeUser(String name, String cellphoneNumber)
	{
		User user = new User();
		user.setName(name);
		user.setCellphoneNumber(cellphoneNumber);
		
		return user;
	}
}
