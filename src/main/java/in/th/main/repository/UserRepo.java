package in.th.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.th.main.entites.User;


public interface UserRepo extends JpaRepository<User, Long>
{
	User findByEmail(String email);
}
