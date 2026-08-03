package com.example.SpringAOP2.aspect;
 import org.aspectj.lang.annotation.Pointcut;
 import org.springframework.stereotype.Component;

@Component
public class ApplicationPointcuts {


    @Pointcut("within(com.example.SpringAOP2.controller..*)")
    public void controllerMethods(){}

    @Pointcut("within(com.example.SpringAOP2.controller..*)")
    public void serviceMethods(){}


    @Pointcut("execution( public * *(..)")
    public void publicMethods(){}

    @Pointcut( "publicMethods() " +"serviceMethods()")
    public void publicServiceMethods(){}


}
