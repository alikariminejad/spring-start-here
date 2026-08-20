package org.example.main;

import org.example.Parrot;
import org.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main{
    public static void main(String[] args){
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        Parrot p1 = context.getBean("parrot1",Parrot.class);
        System.out.println(p1.getName());

        Parrot p2 = context.getBean("parrot2",Parrot.class);
        System.out.println(p2.getName());

        Parrot p3 = context.getBean("anotherParrot", Parrot.class);
        System.out.println(p3.getName());

        Parrot primary_parrot = context.getBean(Parrot.class);
        System.out.println(primary_parrot.getName());

        String s = context.getBean("bean1",String.class);
        System.out.println(s);

        Integer n = context.getBean("bean2",Integer.class);
        System.out.println(n);
    }
}