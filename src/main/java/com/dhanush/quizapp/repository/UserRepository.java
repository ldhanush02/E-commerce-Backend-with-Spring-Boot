package com.dhanush.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.dhanush.quizapp.models.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("select p.name from User p where p.name like CONCAT('%',:name,'%') order by p.name ASC")
    List<String> findByNameAndSorted(String name);
}
