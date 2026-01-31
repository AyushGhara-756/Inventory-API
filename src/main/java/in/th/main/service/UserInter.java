package in.th.main.service;

import in.th.main.entites.User;

public interface UserInter {

	public boolean register(User user);
	public User login(String email,String password);
}
