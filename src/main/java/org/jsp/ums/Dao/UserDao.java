package org.jsp.ums.Dao;

import java.util.List;
import java.util.Optional;

import org.jsp.ums.Entity.User;
import org.jsp.ums.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;


@Repository
public class UserDao {
    
	@Autowired
	UserRepository Repository;

	public User saveUser(User u) {
		return Repository.save(u);
	}

	public List<User> findallUsers() {
		
		return Repository.findAll();
	}

	

	public Optional<User> findUserById(int id) {
		return Repository.findById(id);
	}
	

	public void deleteUserById(int id) {
		Repository.deleteById(id);
	}


	
}
