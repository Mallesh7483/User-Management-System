package org.jsp.ums.Service;

import java.util.List;
import java.util.Optional;

import org.jsp.ums.Dao.UserDao;
import org.jsp.ums.Entity.User;
import org.jsp.ums.responsestructure.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	@Autowired
	UserDao dao;

	ResponseStructure rs = new ResponseStructure();

	public ResponseEntity<?> saveUser(User u) {
		User savedUser = dao.saveUser(u);
		rs.setStatus(201);
		rs.setMessage("user saved successfully");
		rs.setBody(savedUser);
		return ResponseEntity.status(201).body(rs);

	}

	public ResponseEntity<?> findallUsers() {
		     List <User> ul= dao.findallUsers();
		    ResponseStructure rs = new ResponseStructure();
		     rs.setStatus(201);
			rs.setMessage("All User found successfully");
			rs.setBody(ul);
		return ResponseEntity.status(200).body(rs);
	}

	public ResponseEntity<?> findUserById(int id) {

		Optional<User> optional = dao.findUserById(id);

		if (optional.isPresent()) {
			User user = optional.get();
			ResponseStructure rs = new ResponseStructure();
			rs.setStatus(200);
			rs.setMessage("User Found Successfully");
			rs.setBody(user);
			return ResponseEntity.status(200).body(rs);
		} else {
			ResponseStructure rs = new ResponseStructure();
			rs.setStatus(404);
			rs.setMessage("Invalid User Id, Unable to find User");
			rs.setBody(null);
			return ResponseEntity.status(404).body(rs);
		}

	}
	public ResponseEntity<?> deleteUserById(int id) {
		Optional<User> optional = dao.findUserById(id);
		if (optional.isPresent()) {
			dao.deleteUserById(id);
			return ResponseEntity.status(200)
					.body(new ResponseStructure(200, "User Deleted Successfully", "User Deleted"));
		} else {
			return ResponseEntity.status(400)
					.body(new ResponseStructure(400, "Invalid User Id, Unable to Delete", "User Not Deleted"));
		}
	}
	
}
