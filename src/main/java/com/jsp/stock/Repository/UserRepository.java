package com.jsp.stock.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.stock.Entity.User;

public interface UserRepository extends JpaRepository<User, Long >{

	User findByUsername(String username);

}
