package com.example.SpringAOP2.aspect;

import com.example.SpringAOP2.customAnnotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.springframework.stereotype.Component;

import java.sql.SQLException;

@Component
public class CustomAnnotationAspect {


    @Around("@annotation(trackExecutionTime)")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint , TrackExecutionTime trackExecutionTime) throws Throwable {
        System.out.println(joinPoint.getSignature().getName() + " :  all Method Intercepted");

        long startingTime=System.currentTimeMillis();

        try{
            return joinPoint.proceed();

        }
        finally {
            System.out.println("Getting all student  completed");

            long endTime=System.currentTimeMillis();
            long totalTime=endTime-startingTime;

            long warnAfter=trackExecutionTime.warnAfter();


            String operation=trackExecutionTime.operation();

            if(operation.isBlank()){
                operation=joinPoint.getSignature().getName();
            }
            if(totalTime >= warnAfter){
                System.out.println("Slow operation alert ");
                System.out.println("total time taken by  method" + operation+" : " + totalTime);

            }else {

                System.out.println("total time taken by  method" + operation + " : " + totalTime);
            }

        }
    }

}
