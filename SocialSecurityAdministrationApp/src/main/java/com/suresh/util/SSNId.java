package com.suresh.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

import org.hibernate.annotations.IdGeneratorType;

import com.suresh.generator.SSNGenerator;
@Retention(RetentionPolicy.RUNTIME)
@IdGeneratorType(SSNGenerator.class)
public @interface SSNId {

}
