package com.example.SpringAOP2.controller;


import com.example.SpringAOP2.dto.CreateRequestDTO;
import com.example.SpringAOP2.dto.CreateResponseDTO;
import com.example.SpringAOP2.entity.Student;
import com.example.SpringAOP2.service.StudentService;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    StudentService studentService;

    public  StudentController (StudentService s){
        this.studentService=s;
    }

    @PostMapping
    public ResponseEntity<CreateResponseDTO> createStudent(@RequestBody CreateRequestDTO student){
        CreateResponseDTO c=studentService.createStudent(student);

        return ResponseEntity.ok(c);
    }







    @PostMapping("{id}")
    public ResponseEntity<CreateResponseDTO> getOneStudent(@PathVariable Long id){
        CreateResponseDTO c=studentService.getOneStudent(id);

        return ResponseEntity.ok(c);
    }
    @PostMapping
    public ResponseEntity<CreateResponseDTO> getAllStudent(){
        CreateResponseDTO c=studentService.getAllStudent( );

        return ResponseEntity.ok(c);
    }








    @PutMapping("{id}")
    public ResponseEntity<CreateResponseDTO> updateStudent(@PathVariable Long id){
        CreateResponseDTO c=studentService.updateOneStudent(id);

        return ResponseEntity.ok(c);
    }







    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteOneStudent(@PathVariable  Long id){
        String studentResponse=studentService.deleteOneStudent(id);

        return ResponseEntity.ok(studentResponse);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAllStudent( ){
        String studentResponse=studentService.deleteAllStudent( );

        return ResponseEntity.ok(studentResponse);
    }




    @PatchMapping("softDelete/{id}")
    public ResponseEntity<String> softDeleteOneStudent(@PathVariable  Long id){
        String studentResponse=studentService.softDeleteOneStudent(id);

        return ResponseEntity.ok(studentResponse);
    }

    @PatchMapping("/softDeleteAll")
    public ResponseEntity<String> softDeleteAllStudent( ){
        String studentResponse=studentService.softDeleteAllStudent( );

        return ResponseEntity.ok(studentResponse);
    }






    @PatchMapping("removeOneSoftDelete/{id}")
    public ResponseEntity<String> removeSoftDeleteOneStudent(@PathVariable  Long id){
         String studentResponse=studentService.removeSoftDeleteOneStudent(id);

        return ResponseEntity.ok(studentResponse);
    }

    @PatchMapping("removeAllSoftDelete")
    public ResponseEntity<String> removeSoftDeleteAllStudent( ){
        String studentResponse=studentService.removeSoftDeleteAllStudent( );

        return ResponseEntity.ok(studentResponse);
    }


}
