package org.jsp.ums.Repository;

import org.jsp.ums.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User, Integer>{

}
