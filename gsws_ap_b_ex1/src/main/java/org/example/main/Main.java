package org.example.main;

import org.example.main.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        Parrot p = new Parrot();
        p.setName("KiKi");

        Supplier<Parrot> parrotSupplier = () -> p;
        context.registerBean("parrot1", Parrot.class, parrotSupplier);

        Parrot x = context.getBean("parrot1", Parrot.class);
        System.out.println(x.getName());
    }
}