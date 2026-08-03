package com.example.SpringAOP2.service;


 import com.example.SpringAOP2.customAnnotation.TrackExecutionTime;
import com.example.SpringAOP2.dto.CreateRequestDTO;
import com.example.SpringAOP2.dto.CreateResponseDTO;
import com.example.SpringAOP2.entity.Student;
import com.example.SpringAOP2.exception.DuplicateResourceException;
import com.example.SpringAOP2.exception.ResourceNotFoundException;
import com.example.SpringAOP2.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService (StudentRepository s){
        this.studentRepository=s;
    }


    @TrackExecutionTime(warnAfter = 1500 ,operation = "creating student Operation")
    public CreateResponseDTO createStudent(CreateRequestDTO createRequestDTO) {
        String email=createRequestDTO.getEmail();
         boolean exist=checkExistByEmail(email);

        if(exist){
            throw  new DuplicateResourceException("Student with email " + email +" already exist");
        }

        Student student =mapToEntity(createRequestDTO);
        CreateResponseDTO responseDTO=mapToDTO(student);

        return  responseDTO;
    }





    public  CreateResponseDTO getOneStudent(long id){
       Student student= studentRepository
               .existByIdAndDeletedFalse(id)
               .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));

       return mapToDTO(student);
    }


    @TrackExecutionTime
    public  CreateResponseDTO getAllStudent(){
        Student student= studentRepository
                .existByDeletedFalse( )
                .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));

        return mapToDTO(student);
    }





    public  CreateResponseDTO updateOneStudent(long id){
        Student student= studentRepository
                .existByIdAndDeletedFalse( id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));

        return mapToDTO(student);
    }





    public  String deleteOneStudent(long id){
         studentRepository.deleteById(id);
        String s="soft deleted student with is  "+ id;

        return  s;
    }


    public  String deleteAllStudent(){
         studentRepository.deleteAll();

        return "Soft deleted alll student ";

     }





    public  String softDeleteOneStudent(long id){
        Student student= studentRepository
                .existByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));

        student.setDeleted(true);
        studentRepository.save(student);


        String s="soft deleted student with is  "+ id;

        return  s;
    }


    public   String softDeleteAllStudent(){
        Student student= studentRepository
                .existByDeletedFalse( )
                .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));

        student.setDeleted(true);
        studentRepository.save(student);

        return "Soft deleted alll student ";
    }









    public  String removeSoftDeleteOneStudent(long id){
        Student student= studentRepository
                .existByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));

        student.setDeleted(true);
        studentRepository.save(student);


        String s="Remove soft deleted student with id " + id;

        return  s;
    }


    public  String removeSoftDeleteAllStudent(){
        Student student= studentRepository
                .existByDeletedFalse( )
                .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));

        student.setDeleted(true);
        studentRepository.save(student);

        return  "Remove soft delete from all student";
    }














    public boolean checkExistByEmail(String email){
        return studentRepository.existByEmail(email);
    }



    public Student mapToEntity( CreateRequestDTO requestDTO){
        Student student=new Student();

        student.setName(requestDTO.getName());
        student.setAge(requestDTO.getAge());
        student.setEmail(requestDTO.getEmail());

        student.setDeleted(false);

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(student);

        return student;

    }
    public CreateResponseDTO mapToDTO(  Student student){

        CreateResponseDTO createResponseDTO=new CreateResponseDTO();

        createResponseDTO.setName(student.getName());
        createResponseDTO.setAge(student.getAge());
        createResponseDTO.setEmail(student.getEmail());

        createResponseDTO.setDeleted(false);

        createResponseDTO.setCreatedAt(LocalDateTime.now());
        createResponseDTO.setUpdatedAt(LocalDateTime.now());

        createResponseDTO.setMessage("Student created successfully");

        return createResponseDTO;
    }


}
