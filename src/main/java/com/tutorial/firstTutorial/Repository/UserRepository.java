package com.tutorial.firstTutorial.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tutorial.firstTutorial.Domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{


}
