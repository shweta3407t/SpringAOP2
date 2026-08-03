package com.example.SpringAOP2.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.sql.SQLException;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(* com.example.SpringAOP2.service..*(..))")
    public  void  logBeforeCreate(){
        System.out.println("Method Intercepted before creation");
    }


//    @After("within( com.example.SpringAOP2.service..*)")
//    public  void  logAfterGetOneStudent(){
//        System.out.println("successfully get one student");
//    }
//
//
//
//    //method level
//    @Around("@annotation(java.lang.annotation.TrackExecutionTime)")
//    public Object logStudentBeforeCreate(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println(joinPoint.getSignature().getName() + " :  all Method Intercepted");
//
//
//        try{
//           return joinPoint.proceed();
//
//        } catch (SQLException e) {
//            System.out.println(e + " Exception acured");
//            throw new RuntimeException(e);
//        }
//        finally {
//            System.out.println("Getting all student  completed");
//        }
//    }
//
//
//    @Before("bean(studentService)")
//    public  void  logBeforeAllMethod(){
//        System.out.println("Method Intercepted");
//    }
//
//
//
//
//
//
//
//
//
//
//    //named pointcut
//    @Pointcut("within(com.example.SpringAOP2.controller.StudentController)" +
//            "&&" +
//            "execution(public * *(..)")
//    public  void logPublicServiceMethod(){}
//
//
//
//    @Before("logPublicServiceMethod()")
//    public void  logPublicMethodBeforeCreate(){
//        System.out.println("Method Intercepted");
//    }
//
//
//
//
//
//
// @Before("@args(com.example.SpringAOP2.customAnnotation.TrackExecutionTime)")
//    public  void  logBeforeCreate1(){
//     System.out.println("Method Intercepted");
// }
//    @Before("args(com.example.SpringAOP2.entity.Student)")
//    public  void  logBeforeCreate2(){
//        System.out.println("Method Intercepted");
//    }
//
//
//
//
//    ////pass as argument and have annotation path this
//    /// class level
//    @Before("@target(org.springframework.stereotype)")
//    public  void  logBeforeCreate3(){
//        System.out.println("Method Intercepted");
//    }
//
//    @Before("@within(org.springframework.stereotype)")
//    public  void  logBeforeCreate4(){
//        System.out.println("Method Intercepted");
//    }
//
//
//
//
//
//

}
