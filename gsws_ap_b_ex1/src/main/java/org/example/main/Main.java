package org.example.main;

import org.example.main.model.Comment;
import org.example.main.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(
                ProjectConfiguration.class
        );
        var comment = new Comment();
        comment.setAuthor("Ali");
        comment.setText("Demo comment");

        var commentService = context.getBean(CommentService.class);
        commentService.publishComment(comment);
    }
}