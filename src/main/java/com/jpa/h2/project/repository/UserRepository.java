package com.jpa.h2.project.repository;

import com.jpa.h2.project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//The repository deals with the database connexions

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
