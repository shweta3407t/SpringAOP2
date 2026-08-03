package com.example.SpringAOP2.repository;

import com.example.SpringAOP2.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student ,Long> {

       boolean existByEmail(String email);

    Optional<Student> existByDeletedFalse( );

      Optional<Student> existByIdAndDeletedFalse(long id);




      //JDBC java







}
