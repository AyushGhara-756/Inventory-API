package in.th.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.th.main.entites.User;
import in.th.main.repository.UserRepo;

@Service
public class UserService implements UserInter {

	@Autowired
	private UserRepo repo;
	
	@Override
	public boolean register(User user) {
		try {
			repo.save(user);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public User login(String email, String password) {
		User user = repo.findByEmail(email);
		if (user!=null && user.getPassword().equals(password)) {
			return user;
		} else {
			return null;
		}
	}
}
