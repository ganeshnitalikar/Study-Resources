package com.sunbeam;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE , ElementType.FIELD , ElementType.METHOD , ElementType.CONSTRUCTOR})
public @interface DevInfo {
	String value( ); // author -- default attribute 
	String designation( ) default "SW DEV"; 
	String company( ) default "SUNBEAM INFO"; 
}
