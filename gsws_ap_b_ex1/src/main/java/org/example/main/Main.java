package org.example.main;

import org.example.main.model.Comment;
import org.example.main.proxies.EmailCommentNotificationProxy;
import org.example.main.repositories.DBCommentRepository;
import org.example.main.services.CommentService;

public class Main {
    public static void main(String[] args) {
        var commentRepository = new DBCommentRepository();
        var commentNotificationProxy = new EmailCommentNotificationProxy();
        var commentService = new CommentService(commentRepository, commentNotificationProxy);

        var comment = new Comment();
        comment.setAuthor("Ali");
        comment.setText("Demo comment");

        commentService.publishComment(comment);
    }
}