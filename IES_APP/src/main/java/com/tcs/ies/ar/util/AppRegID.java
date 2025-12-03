package com.tcs.ies.ar.util;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.hibernate.annotations.IdGeneratorType;
import com.tcs.ies.ar.generator.ARGenerater;
@Documented
@IdGeneratorType(ARGenerater.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
public @interface AppRegID {

}
