package com.example.javacourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaCourseApplication {
    public static void main(String[] args) {
        SpringApplication.run(JavaCourseApplication.class, args);
         String nombre  = "Federico Del Valle";
         String empresa = "NetOne";
         String dominio = "\'com\'ar";

         String cadenaFinal = nombre.replace(" ","").concat(empresa).concat(dominio);

        System.out.println(cadenaFinal);
    }

}
