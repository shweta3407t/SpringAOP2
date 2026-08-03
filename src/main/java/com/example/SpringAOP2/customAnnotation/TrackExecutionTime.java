package com.example.SpringAOP2.customAnnotation;

import java.lang.annotation.*;


@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented

////marker annotaion
//public @interface  TrackExecutionTime {
//
//}


////configured annotation
public @interface  TrackExecutionTime {

    long warnAfter( ) default 2000;
    String operation() default "";
}

